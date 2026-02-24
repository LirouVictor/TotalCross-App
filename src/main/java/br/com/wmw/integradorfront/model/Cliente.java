package br.com.wmw.integradorfront.model;

public class Cliente {

	private Long idLocal;
	private Long idServidor;
	private String nome;
	private TipoPessoa tipoPessoa;
	private String cpfCnpj;
	private String telefone;
	private String email;
	private StatusCliente status;
	private boolean vistoNoSync;

	public Cliente() {

	}

	public Cliente(String nome, TipoPessoa tipoPessoa, String cpfCnpj, String telefone, String email,
			boolean vistoNoSync) {
		this.nome = nome;
		this.tipoPessoa = tipoPessoa;
		this.cpfCnpj = cpfCnpj;
		this.telefone = telefone;
		this.email = email;
		this.status = StatusCliente.NOVO;
		this.vistoNoSync = vistoNoSync;
	}

	public Long getIdLocal() {
		return idLocal;
	}

	public void setIdLocal(Long idLocal) {
		this.idLocal = idLocal;
	}

	public Long getIdServidor() {
		return idServidor;
	}

	public void setIdServidor(Long idServidor) {
		this.idServidor = idServidor;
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

	public void setTipoPessoa(TipoPessoa tipoPessoa) {
		this.tipoPessoa = tipoPessoa;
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

	public StatusCliente getStatus() {
		return status;
	}

	public void setStatus(StatusCliente status) {
		this.status = status;
	}

	public boolean isVistoNoSync() {
		return vistoNoSync;
	}

	public void setVistoNoSync(boolean vistoNoSync) {
		this.vistoNoSync = vistoNoSync;
	}

}
