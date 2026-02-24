package br.com.wmw.integradorfront.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;

import org.junit.Before;
import org.junit.Test;

import br.com.wmw.integradorfront.dao.ClienteDao;
import br.com.wmw.integradorfront.http.ClienteHttpClient;
import br.com.wmw.integradorfront.http.HttpResposta;
import br.com.wmw.integradorfront.http.dto.ClienteDto;
import br.com.wmw.integradorfront.model.Cliente;
import br.com.wmw.integradorfront.model.StatusCliente;
import br.com.wmw.integradorfront.model.TipoPessoa;

public class SincronizacaoServiceTest {

	private ClienteDao dao;
	private ClienteHttpClient client;
	private SincronizacaoService service;

	private Cliente clienteNovo;
	private Cliente clienteModificado;
	private Cliente clienteDeletado;

	@Before
	public void setUp() {
		dao = mock(ClienteDao.class);
		client = mock(ClienteHttpClient.class);
		service = new SincronizacaoService(dao, client);

		clienteNovo = new Cliente();
		clienteNovo.setIdLocal(1L);
		clienteNovo.setIdServidor(null);
		clienteNovo.setNome("João Silva");
		clienteNovo.setTipoPessoa(TipoPessoa.FISICA);
		clienteNovo.setCpfCnpj("11144477735");
		clienteNovo.setTelefone("48999999999");
		clienteNovo.setStatus(StatusCliente.NOVO);

		clienteModificado = new Cliente();
		clienteModificado.setIdLocal(2L);
		clienteModificado.setIdServidor(10L);
		clienteModificado.setNome("Maria Santos");
		clienteModificado.setTipoPessoa(TipoPessoa.FISICA);
		clienteModificado.setCpfCnpj("22233344405");
		clienteModificado.setTelefone("48988888888");
		clienteModificado.setStatus(StatusCliente.MODIFICADO);

		clienteDeletado = new Cliente();
		clienteDeletado.setIdLocal(3L);
		clienteDeletado.setIdServidor(20L);
		clienteDeletado.setNome("Empresa X");
		clienteDeletado.setStatus(StatusCliente.DELETADO);
	}

	//Atualizar Clientes No Servidor
	@Test
	public void deveAtualizarClienteNoServidor_HTTP200() throws SQLException {
		when(dao.buscarPorStatus(StatusCliente.MODIFICADO)).thenReturn(Arrays.asList(clienteModificado));
		when(dao.buscarPorStatus(StatusCliente.NOVO)).thenReturn(new ArrayList<>());
		when(dao.buscarPorStatus(StatusCliente.DELETADO)).thenReturn(new ArrayList<>());
		when(client.put(any(ClienteDto.class))).thenReturn(new HttpResposta(200, ""));
		when(client.get()).thenReturn(new HttpResposta(200, "[]"));

		ResultadoSincronizacao res = service.sincronizar();

		assertEquals(1, res.atualizados);
		assertTrue(res.erros.isEmpty());
	}

	@Test
	public void deveReenviarClienteModificado_QuandoServidorRetorna404() throws SQLException {
		when(dao.buscarPorStatus(StatusCliente.MODIFICADO)).thenReturn(Arrays.asList(clienteModificado));
		when(dao.buscarPorStatus(StatusCliente.NOVO)).thenReturn(new ArrayList<>());
		when(dao.buscarPorStatus(StatusCliente.DELETADO)).thenReturn(new ArrayList<>());
		when(client.put(any(ClienteDto.class))).thenReturn(new HttpResposta(404, ""));
		when(client.get()).thenReturn(new HttpResposta(200, "[]"));

		ResultadoSincronizacao res = service.sincronizar();

		assertEquals(0, res.atualizados);
		verify(dao).atualizarAposSincronizacao(clienteModificado.getIdLocal(), null, StatusCliente.NOVO);
	}

	@Test
	public void deveMarcaSemConexao_QuandoPutRetorna0() throws SQLException {
		when(dao.buscarPorStatus(StatusCliente.MODIFICADO)).thenReturn(Arrays.asList(clienteModificado));
		when(dao.buscarPorStatus(StatusCliente.NOVO)).thenReturn(new ArrayList<>());
		when(dao.buscarPorStatus(StatusCliente.DELETADO)).thenReturn(new ArrayList<>());
		when(client.put(any(ClienteDto.class))).thenReturn(new HttpResposta(0, ""));
		when(client.get()).thenReturn(new HttpResposta(200, "[]"));

		ResultadoSincronizacao res = service.sincronizar();

		assertTrue(res.semConexao);
	}

	@Test
	public void deveRegistrarErro_QuandoPutRetornaCodigoInesperado() throws SQLException {
		when(dao.buscarPorStatus(StatusCliente.MODIFICADO)).thenReturn(Arrays.asList(clienteModificado));
		when(dao.buscarPorStatus(StatusCliente.NOVO)).thenReturn(new ArrayList<>());
		when(dao.buscarPorStatus(StatusCliente.DELETADO)).thenReturn(new ArrayList<>());
		when(client.put(any(ClienteDto.class))).thenReturn(new HttpResposta(500, "Erro interno"));
		when(client.get()).thenReturn(new HttpResposta(200, "[]"));

		ResultadoSincronizacao res = service.sincronizar();

		assertEquals(1, res.erros.size());
	}

	// Enviar Novos Clientes
	@Test
	public void deveEnviarClienteNovo_HTTP201() throws SQLException {
		when(dao.buscarPorStatus(StatusCliente.MODIFICADO)).thenReturn(new ArrayList<>());
		when(dao.buscarPorStatus(StatusCliente.NOVO)).thenReturn(Arrays.asList(clienteNovo));
		when(dao.buscarPorStatus(StatusCliente.DELETADO)).thenReturn(new ArrayList<>());
		when(client.post(any(ClienteDto.class))).thenReturn(new HttpResposta(201, "{\"id\":99}"));
		when(client.get()).thenReturn(new HttpResposta(200, "[]"));

		ResultadoSincronizacao res = service.sincronizar();

		assertEquals(1, res.enviados);
		verify(dao).atualizarAposSincronizacao(eq(clienteNovo.getIdLocal()), anyLong(), eq(StatusCliente.SINCRONIZADO));
	}

	@Test
	public void deveRegistrarErro_QuandoPostRetorna400() throws SQLException {
		when(dao.buscarPorStatus(StatusCliente.MODIFICADO)).thenReturn(new ArrayList<>());
		when(dao.buscarPorStatus(StatusCliente.NOVO)).thenReturn(Arrays.asList(clienteNovo));
		when(dao.buscarPorStatus(StatusCliente.DELETADO)).thenReturn(new ArrayList<>());
		when(client.post(any(ClienteDto.class))).thenReturn(new HttpResposta(400, "CPF já cadastrado"));
		when(client.get()).thenReturn(new HttpResposta(200, "[]"));

		ResultadoSincronizacao res = service.sincronizar();

		assertEquals(1, res.erros.size());
		assertEquals(0, res.enviados);
	}

	@Test
	public void deveMarcaSemConexao_QuandoPostRetorna0() throws SQLException {
		when(dao.buscarPorStatus(StatusCliente.MODIFICADO)).thenReturn(new ArrayList<>());
		when(dao.buscarPorStatus(StatusCliente.NOVO)).thenReturn(Arrays.asList(clienteNovo));
		when(dao.buscarPorStatus(StatusCliente.DELETADO)).thenReturn(new ArrayList<>());
		when(client.post(any(ClienteDto.class))).thenReturn(new HttpResposta(0, ""));
		when(client.get()).thenReturn(new HttpResposta(200, "[]"));

		ResultadoSincronizacao res = service.sincronizar();

		assertTrue(res.semConexao);
	}

	//Deletar Clientes No Servidor
	@Test
	public void deveDeletarClienteNoServidor_HTTP200() throws SQLException {
		when(dao.buscarPorStatus(StatusCliente.MODIFICADO)).thenReturn(new ArrayList<>());
		when(dao.buscarPorStatus(StatusCliente.NOVO)).thenReturn(new ArrayList<>());
		when(dao.buscarPorStatus(StatusCliente.DELETADO)).thenReturn(Arrays.asList(clienteDeletado));
		when(client.delete(clienteDeletado.getIdServidor())).thenReturn(new HttpResposta(200, ""));
		when(client.get()).thenReturn(new HttpResposta(200, "[]"));

		ResultadoSincronizacao res = service.sincronizar();

		assertEquals(1, res.deletados);
		verify(dao).deletar(clienteDeletado.getIdLocal());
	}

	@Test
	public void deveDeletarClienteLocal_QuandoServidorRetorna404() throws SQLException {
		when(dao.buscarPorStatus(StatusCliente.MODIFICADO)).thenReturn(new ArrayList<>());
		when(dao.buscarPorStatus(StatusCliente.NOVO)).thenReturn(new ArrayList<>());
		when(dao.buscarPorStatus(StatusCliente.DELETADO)).thenReturn(Arrays.asList(clienteDeletado));
		when(client.delete(clienteDeletado.getIdServidor())).thenReturn(new HttpResposta(404, ""));
		when(client.get()).thenReturn(new HttpResposta(200, "[]"));

		ResultadoSincronizacao res = service.sincronizar();

		assertEquals(1, res.deletados);
		verify(dao).deletar(clienteDeletado.getIdLocal());
	}

	//Baixar Clientes Do Servidor
	@Test
	public void deveMarcaSemConexao_QuandoGetRetorna0() throws SQLException {
		when(dao.buscarPorStatus(StatusCliente.MODIFICADO)).thenReturn(new ArrayList<>());
		when(dao.buscarPorStatus(StatusCliente.NOVO)).thenReturn(new ArrayList<>());
		when(dao.buscarPorStatus(StatusCliente.DELETADO)).thenReturn(new ArrayList<>());
		when(client.get()).thenReturn(new HttpResposta(0, ""));

		ResultadoSincronizacao res = service.sincronizar();

		assertTrue(res.semConexao);
	}

	@Test
	public void deveBaixarClienteNovo_QuandoNaoExisteLocalmente() throws SQLException {
		when(dao.buscarPorStatus(StatusCliente.MODIFICADO)).thenReturn(new ArrayList<>());
		when(dao.buscarPorStatus(StatusCliente.NOVO)).thenReturn(new ArrayList<>());
		when(dao.buscarPorStatus(StatusCliente.DELETADO)).thenReturn(new ArrayList<>());
		when(client.get()).thenReturn(new HttpResposta(200,
				"[{\"id\":1,\"nome\":\"Carlos\",\"tipoPessoa\":\"FISICA\",\"cpfCnpj\":\"11144477735\",\"telefone\":\"48999999999\",\"email\":\"\"}]"));
		when(dao.buscarPorCpfCnpj("11144477735")).thenReturn(null);

		ResultadoSincronizacao res = service.sincronizar();

		assertEquals(1, res.baixados);
		verify(dao).inserirDoServidor(any(Cliente.class));
	}
}