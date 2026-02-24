package br.com.wmw.integradorfront.service;

import java.sql.SQLException;
import java.util.List;

import br.com.wmw.integradorfront.dao.ClienteDao;
import br.com.wmw.integradorfront.dao.ConfiguracaoDao;
import br.com.wmw.integradorfront.http.ClienteHttpClient;
import br.com.wmw.integradorfront.http.HttpResposta;
import br.com.wmw.integradorfront.http.dto.ClienteDto;
import br.com.wmw.integradorfront.model.Cliente;
import br.com.wmw.integradorfront.model.StatusCliente;
import totalcross.json.JSONObject;
import totalcross.sys.Time;

public class SincronizacaoService {

	private ClienteDao dao;
	private ClienteHttpClient client;

	public SincronizacaoService() {
		this(new ClienteDao(), new ClienteHttpClient());
	}

	//Construtor para utilizar mock
	public SincronizacaoService(ClienteDao dao, ClienteHttpClient client) {
		this.dao = dao;
		this.client = client;
	}

	public ResultadoSincronizacao sincronizar() {
		ResultadoSincronizacao res = new ResultadoSincronizacao();

		try {
			atualizarClientesNoServidor(res);
			enviarNovosClientes(res);
			deletarClientesNoServidor(res);
			baixarClientesDoServidor(res);
		} catch (SQLException e) {
			res.erroCritico = "Erro de banco: " + e.getMessage();
		}

		try {
			ConfiguracaoDao configDao = new ConfiguracaoDao();

			Time agora = new Time();
			String dataHora = (agora.day < 10 ? "0" : "") + agora.day + "/" + (agora.month < 10 ? "0" : "")
					+ agora.month + "/" + agora.year + " - " + (agora.hour < 10 ? "0" : "") + agora.hour + ":"
					+ (agora.minute < 10 ? "0" : "") + agora.minute;
			configDao.salvar("ultima_sincronizacao", dataHora);

		} catch (SQLException e) {
			res.erroCritico = "Erro ao salvar timestamp: " + e.getMessage();
		}

		return res;
	}

	private void atualizarClientesNoServidor(ResultadoSincronizacao res) throws SQLException {
		List<Cliente> modificados = dao.buscarPorStatus(StatusCliente.MODIFICADO);
		for (Cliente cliente : modificados) {
			HttpResposta resposta = client.put(new ClienteDto(cliente));

			switch (resposta.getCodigo()) {
			case 200:
				dao.atualizarAposSincronizacao(cliente.getIdLocal(), cliente.getIdServidor(),
						StatusCliente.SINCRONIZADO);
				res.atualizados++;
				break;
			case 404:
				dao.atualizarAposSincronizacao(cliente.getIdLocal(), null, StatusCliente.NOVO);
				break;
			case 0:
				res.semConexao = true;
				break;
			default:
				res.erros.add(cliente.getNome() + ": " + resposta.getCorpo());
				break;
			}
		}
	}

	private void enviarNovosClientes(ResultadoSincronizacao res) throws SQLException {
		List<Cliente> novos = dao.buscarPorStatus(StatusCliente.NOVO);
		for (Cliente cliente : novos) {
			HttpResposta resposta = client.post(new ClienteDto(cliente));

			switch (resposta.getCodigo()) {
			case 201:
				long idServidor = new JSONObject(resposta.getCorpo()).getLong("id");
				dao.atualizarAposSincronizacao(cliente.getIdLocal(), idServidor, StatusCliente.SINCRONIZADO);
				res.enviados++;
				break;
			case 0:
				res.semConexao = true;
				break;
			default:
				res.erros.add(cliente.getNome() + ": " + resposta.getCorpo());
				break;
			}
		}
	}

	private void deletarClientesNoServidor(ResultadoSincronizacao res) throws SQLException {
		List<Cliente> deletados = dao.buscarPorStatus(StatusCliente.DELETADO);
		for (Cliente cliente : deletados) {
			Long idServidor = cliente.getIdServidor() != null ? cliente.getIdServidor() : 0L;
			HttpResposta resposta = client.delete(idServidor);

			switch (resposta.getCodigo()) {
			case 200:
			case 404:
				dao.deletar(cliente.getIdLocal());
				res.deletados++;
				break;
			case 0:
				res.semConexao = true;
				break;
			default:
				res.erros.add(cliente.getNome() + ": " + resposta.getCorpo());
				break;
			}
		}
	}

	private void baixarClientesDoServidor(ResultadoSincronizacao res) throws SQLException {
		dao.resetarVistoSync();
		HttpResposta resposta = client.get();

		switch (resposta.getCodigo()) {
		case 200:
			List<ClienteDto> clientesServidor = ClienteDto.converterJsonParaClienteDto(resposta.getCorpo());
			boolean erroNoLoop = false;

			for (ClienteDto clienteDto : clientesServidor) {
				try {
					Cliente clienteBuscado = dao.buscarPorCpfCnpj(clienteDto.getCpfCnpj());

					if (clienteBuscado == null) {
						dao.inserirDoServidor(clienteDto.toCliente());
						res.baixados++;
					} else {
						if (clienteBuscado.getStatus().equals(StatusCliente.SINCRONIZADO)) {
							if (dadosDiferentes(clienteBuscado.getTelefone(), clienteDto.getTelefone())
									|| dadosDiferentes(clienteBuscado.getEmail(), clienteDto.getEmail())) {
								dao.atualizarAposDownload(clienteBuscado.getIdLocal(), clienteDto.getTelefone(),
										clienteDto.getEmail());
								res.atualizadoNoApp++;
							} else {
								dao.atualizarAposSincronizacao(clienteBuscado.getIdLocal(),
										clienteBuscado.getIdServidor(), clienteBuscado.getStatus());
							}
						} else {
							dao.atualizarAposSincronizacao(clienteBuscado.getIdLocal(), clienteBuscado.getIdServidor(),
									clienteBuscado.getStatus());
						}
					}
				} catch (SQLException e) {
					erroNoLoop = true;
					res.erros.add("Erro ao processar " + clienteDto.getNome() + ": " + e.getMessage());
				}
			}

			if (!erroNoLoop) {
				res.removidosDoServidor = dao.deletarNaoVistos();
			}
			break;
		case 0:
			res.semConexao = true;
			break;

		default:
			res.erros.add(resposta.getCodigo() + ": " + resposta.getCorpo());
			break;
		}
	}

	public String dataUltimaSync() {
		try {
			ConfiguracaoDao configDao = new ConfiguracaoDao();
			String dataHora = configDao.buscar("ultima_sincronizacao");

			if (dataHora != null) {
				return (dataHora);
			} else {
				return ("Nenhuma sincronização realizada");
			}
		} catch (SQLException e) {
			return ("Erro ao carregar data");
		}
	}

	private boolean dadosDiferentes(String local, String servidor) {
		if (local == null && servidor == null)
			return false;
		if (local == null || servidor == null)
			return true;
		return !local.equals(servidor);
	}

}
