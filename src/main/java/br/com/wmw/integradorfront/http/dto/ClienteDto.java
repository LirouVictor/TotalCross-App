package br.com.wmw.integradorfront.http.dto;

import java.util.ArrayList;
import java.util.List;

import br.com.wmw.integradorfront.model.Cliente;
import br.com.wmw.integradorfront.model.StatusCliente;
import br.com.wmw.integradorfront.model.TipoPessoa;
import totalcross.json.JSONArray;
import totalcross.json.JSONObject;

public class ClienteDto {

	private Long id;
	private String nome;
	private TipoPessoa tipoPessoa;
	private String cpfCnpj;
	private String telefone;
	private String email;

	public ClienteDto() {

	}

	public ClienteDto(Cliente cliente) {
		this.id = cliente.getIdServidor();
		this.nome = cliente.getNome();
		this.tipoPessoa = cliente.getTipoPessoa();
		this.cpfCnpj = cliente.getCpfCnpj();
		this.telefone = cliente.getTelefone();
		this.email = cliente.getEmail();
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public TipoPessoa getTipoPessoa() {
		return tipoPessoa;
	}

	public void setTipoPessoa(String tipoPessoa) {
		this.tipoPessoa = TipoPessoa.valueOf(tipoPessoa);
	}

	public String getCpfCnpj() {
		return cpfCnpj;
	}

	public void setCpfCnpj(String cpfCnpj) {
		this.cpfCnpj = cpfCnpj;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Cliente toCliente() {
		Cliente cliente = new Cliente();
		cliente.setIdServidor(this.id);
		cliente.setNome(this.nome);
		cliente.setTipoPessoa(this.tipoPessoa);
		cliente.setCpfCnpj(this.cpfCnpj);
		cliente.setTelefone(this.telefone);
		cliente.setEmail(this.email);
		cliente.setStatus(StatusCliente.SINCRONIZADO);
		cliente.setVistoNoSync(true);
		return cliente;
	}

	public static List<ClienteDto> converterJsonParaClienteDto(String corpoResposta) {
		List<ClienteDto> clientes = new ArrayList<ClienteDto>();
		JSONArray array = new JSONArray(corpoResposta);

		for (int i = 0; i < array.length(); i++) {
			JSONObject obj = array.getJSONObject(i);
			ClienteDto clienteDto = new ClienteDto();
			clienteDto.setId(obj.getLong("id"));
			clienteDto.setNome(obj.getString("nome"));
			clienteDto.setTipoPessoa(obj.getString("tipoPessoa"));
			clienteDto.setCpfCnpj(obj.getString("cpfCnpj"));
			clienteDto.setTelefone(obj.getString("telefone"));
			clienteDto.setEmail(obj.optString("email", ""));
			clientes.add(clienteDto);
		}
		return clientes;

	}

}
