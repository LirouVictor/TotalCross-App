package br.com.wmw.integradorfront.http;

public class HttpResposta {

	private int codigo;
	private String corpo;

	public HttpResposta(int codigo, String corpo) {
		this.codigo = codigo;
		this.corpo = corpo;
	}

	public int getCodigo() {
		return codigo;
	}

	public String getCorpo() {
		return corpo;
	}

}
