package br.com.wmw.integradorfront.service;

import java.sql.SQLException;
import java.util.List;

import br.com.wmw.integradorfront.dao.ClienteDao;
import br.com.wmw.integradorfront.model.Cliente;
import br.com.wmw.integradorfront.model.StatusCliente;

public class ClienteService {

	private ClienteDao clienteDao;

	public ClienteService() {
		this(new ClienteDao());
	}

	//Construtor para utilizar mock
	public ClienteService(ClienteDao clienteDao) {
		this.clienteDao = clienteDao;
	}

	public void inserir(Cliente cliente) throws SQLException {
		clienteDao.inserir(cliente);
	}

	public void atualizar(Cliente cliente) throws SQLException {
		clienteDao.atualizar(cliente.getTelefone(), cliente.getEmail(), cliente.getStatus(), cliente.getIdLocal());
	}

	public void deletar(Cliente cliente) throws SQLException {
		if (cliente.getIdServidor() == null) {
			clienteDao.deletar(cliente.getIdLocal());
		} else {
			cliente.setStatus(StatusCliente.DELETADO);
			clienteDao.atualizarComStatusDeletado(cliente.getIdLocal(), cliente.getStatus());
		}
	}

	public List<Cliente> listar() throws SQLException {
		return clienteDao.listar();
	}

	public int contarTodos() throws SQLException {
		return clienteDao.contarTodos();
	}

	public int contarNaoSincronizados() throws SQLException {
		return clienteDao.contarNaoSincronizados();
	}

}
