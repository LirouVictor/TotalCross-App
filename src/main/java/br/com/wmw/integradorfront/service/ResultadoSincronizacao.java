package br.com.wmw.integradorfront.service;

import java.util.ArrayList;
import java.util.List;

public class ResultadoSincronizacao {

	public int enviados = 0;
	public int deletados = 0;
	public int atualizados = 0;
	public int baixados = 0;
	public int atualizadoNoApp = 0;
	public int removidosDoServidor = 0;
	public boolean semConexao = false;
	public List<String> erros = new ArrayList<>();
	public String erroCritico;


}
