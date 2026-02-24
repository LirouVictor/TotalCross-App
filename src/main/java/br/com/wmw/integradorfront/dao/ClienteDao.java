package br.com.wmw.integradorfront.dao;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.wmw.integradorfront.model.Cliente;
import br.com.wmw.integradorfront.model.StatusCliente;
import br.com.wmw.integradorfront.model.TipoPessoa;
import br.com.wmw.integradorfront.util.DatabaseManager;
import totalcross.sql.Connection;
import totalcross.sql.PreparedStatement;
import totalcross.sql.ResultSet;

public class ClienteDao {

	public boolean inserir(Cliente cliente) throws SQLException {
		String sql = "INSERT INTO cliente (nome, tipo_pessoa, cpf_cnpj, telefone, email, status, visto_na_sincronizacao) VALUES (?, ?, ?, ?, ?, ?, ?)";

		try (Connection conn = DatabaseManager.getConnection(); PreparedStatement pstm = conn.prepareStatement(sql)) {

			pstm.setString(1, cliente.getNome());
			pstm.setString(2, cliente.getTipoPessoa().toString());
			pstm.setString(3, cliente.getCpfCnpj());
			pstm.setString(4, cliente.getTelefone());
			pstm.setString(5, cliente.getEmail());
			pstm.setString(6, cliente.getStatus().toString());
			pstm.setInt(7, cliente.isVistoNoSync() ? 1 : 0);
			pstm.executeUpdate();

			try (PreparedStatement pstmId = conn.prepareStatement("SELECT last_insert_rowid()");
					ResultSet rs = pstmId.executeQuery();) {
				if (rs.next()) {
					cliente.setIdLocal(rs.getLong(1));
				}
			}
			return true;
		}
	}

	public List<Cliente> listar() throws SQLException {
		List<Cliente> clientes = new ArrayList<Cliente>();
		String sql = "SELECT id_local, id_servidor, nome, tipo_pessoa, cpf_cnpj, telefone, email, status, visto_na_sincronizacao FROM cliente WHERE status != 'DELETADO' ORDER BY nome";

		try (Connection conn = DatabaseManager.getConnection(); PreparedStatement pstm = conn.prepareStatement(sql)) {

			transformarResultSetEmCliente(clientes, pstm);
		}
		return clientes;
	}

	public void atualizar(String telefone, String email, StatusCliente status, Long idLocal) throws SQLException {
		String sql = "UPDATE cliente SET telefone = ?, email = ?, status = ? WHERE id_local = ?";

		try (Connection conn = DatabaseManager.getConnection(); PreparedStatement pstm = conn.prepareStatement(sql)) {
			pstm.setString(1, telefone);
			pstm.setString(2, email);
			pstm.setString(3, status.toString());
			pstm.setLong(4, idLocal);
			pstm.executeUpdate();
		}
	}

	public void deletar(Long idLocal) throws SQLException {
		String sql = "DELETE FROM cliente WHERE id_local = ?";

		try (Connection conn = DatabaseManager.getConnection(); PreparedStatement pstm = conn.prepareStatement(sql)) {
			pstm.setLong(1, idLocal);
			pstm.executeUpdate();
		}
	}

	public void atualizarComStatusDeletado(Long idLocal, StatusCliente status) throws SQLException {
		String sql = "UPDATE cliente SET status = ? WHERE id_local = ?";

		try (Connection conn = DatabaseManager.getConnection(); PreparedStatement pstm = conn.prepareStatement(sql)) {
			pstm.setString(1, status.toString());
			pstm.setLong(2, idLocal);
			pstm.executeUpdate();
		}
	}

	public List<Cliente> buscarPorStatus(StatusCliente status) throws SQLException {
		List<Cliente> clientes = new ArrayList<Cliente>();
		String sql = "SELECT * FROM cliente WHERE status = ?";

		try (Connection conn = DatabaseManager.getConnection(); PreparedStatement pstm = conn.prepareStatement(sql)) {
			pstm.setString(1, status.toString());

			transformarResultSetEmCliente(clientes, pstm);
		}
		return clientes;
	}

	public void atualizarAposSincronizacao(Long idLocal, Long idServidor, StatusCliente novoStatus)
			throws SQLException {
		String sql = "UPDATE cliente SET id_servidor = ?, status = ?, visto_na_sincronizacao = ? WHERE id_local = ?";

		try (Connection conn = DatabaseManager.getConnection(); PreparedStatement pstm = conn.prepareStatement(sql)) {

			if (idServidor != null) {
				pstm.setLong(1, idServidor);
			} else {
				pstm.setNull(1, java.sql.Types.BIGINT);
			}

			pstm.setString(2, novoStatus.toString());
			pstm.setLong(3, 1);
			pstm.setLong(4, idLocal);
			pstm.executeUpdate();
		}
	}

	public int deletarNaoVistos() throws SQLException {
		String sql = "DELETE FROM cliente WHERE visto_na_sincronizacao = ? AND status = 'SINCRONIZADO' AND id_servidor IS NOT NULL";

		try (Connection conn = DatabaseManager.getConnection(); PreparedStatement pstm = conn.prepareStatement(sql)) {
			pstm.setLong(1, 0);
			return pstm.executeUpdate();
		}

	}

	public boolean inserirDoServidor(Cliente cliente) throws SQLException {
		String sql = "INSERT INTO cliente (nome, tipo_pessoa, cpf_cnpj, telefone, email, status, visto_na_sincronizacao, id_servidor) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

		try (Connection conn = DatabaseManager.getConnection(); PreparedStatement pstm = conn.prepareStatement(sql)) {

			pstm.setString(1, cliente.getNome());
			pstm.setString(2, cliente.getTipoPessoa().toString());
			pstm.setString(3, cliente.getCpfCnpj());
			pstm.setString(4, cliente.getTelefone());
			pstm.setString(5, cliente.getEmail());
			pstm.setString(6, cliente.getStatus().toString());
			pstm.setInt(7, 1);
			pstm.setLong(8, cliente.getIdServidor());
			pstm.executeUpdate();

			try (PreparedStatement pstmId = conn.prepareStatement("SELECT last_insert_rowid()");
					ResultSet rs = pstmId.executeQuery();) {
				if (rs.next()) {
					cliente.setIdLocal(rs.getLong(1));
				}

			}
			return true;
		}
	}

	public Cliente buscarPorCpfCnpj(String cpfCnpj) throws SQLException {
		List<Cliente> clientes = new ArrayList<Cliente>();
		String sql = "SELECT * FROM cliente WHERE cpf_cnpj = ?";

		try (Connection conn = DatabaseManager.getConnection(); PreparedStatement pstm = conn.prepareStatement(sql)) {
			pstm.setString(1, cpfCnpj.toString());

			transformarResultSetEmCliente(clientes, pstm);
		}
		return clientes.isEmpty() ? null : clientes.get(0);
	}

	public void resetarVistoSync() throws SQLException {
		String sql = "UPDATE cliente SET visto_na_sincronizacao = ?";

		try (Connection conn = DatabaseManager.getConnection(); PreparedStatement pstm = conn.prepareStatement(sql)) {
			pstm.setLong(1, 0);
			pstm.executeUpdate();
		}
	}

	public void atualizarAposDownload(Long idLocal, String telefone, String email) throws SQLException {
		String sql = "UPDATE cliente SET telefone = ?, email = ?, visto_na_sincronizacao = ? WHERE id_local = ?";

		try (Connection conn = DatabaseManager.getConnection(); PreparedStatement pstm = conn.prepareStatement(sql)) {
			pstm.setString(1, telefone);
			pstm.setString(2, email);
			pstm.setLong(3, 1);
			pstm.setLong(4, idLocal);
			pstm.executeUpdate();
		}
	}

	private void transformarResultSetEmCliente(List<Cliente> clientes, PreparedStatement pstm) throws SQLException {
		try (ResultSet rs = pstm.executeQuery()) {
			while (rs.next()) {
				Cliente cliente = new Cliente();
				cliente.setIdLocal(rs.getLong(1));

				long idServidorAux = rs.getLong(2);
				if (rs.wasNull()) {
					cliente.setIdServidor(null);
				} else {
					cliente.setIdServidor(idServidorAux);
				}

				cliente.setNome(rs.getString(3));

				String tipoStr = rs.getString(4);
				if (tipoStr != null) {
					cliente.setTipoPessoa(TipoPessoa.valueOf(tipoStr.toUpperCase()));
				}

				cliente.setCpfCnpj(rs.getString(5));
				cliente.setTelefone(rs.getString(6));
				cliente.setEmail(rs.getString(7));

				String statusStr = rs.getString(8);
				if (statusStr != null) {
					cliente.setStatus(StatusCliente.valueOf(statusStr.toUpperCase()));
				}

				cliente.setVistoNoSync(rs.getBoolean(9));

				clientes.add(cliente);
			}
		} catch (IllegalArgumentException e) {
			throw new SQLException("Erro ao converter valor do banco para Enum: " + e.getMessage());
		}
	}

	public int contarNaoSincronizados() throws SQLException {
		String sql = "SELECT COUNT(*) FROM cliente WHERE status IN ('NOVO', 'MODIFICADO')";

		try (Connection conn = DatabaseManager.getConnection(); PreparedStatement pstm = conn.prepareStatement(sql)) {

			try (ResultSet rs = pstm.executeQuery()) {
				if (rs.next()) {
					return rs.getInt(1);
				}
				return 0;
			}
		}
	}

	public int contarTodos() throws SQLException {
		String sql = "SELECT COUNT(*) FROM cliente WHERE status != 'DELETADO'";

		try (Connection conn = DatabaseManager.getConnection(); PreparedStatement pstm = conn.prepareStatement(sql)) {

			try (ResultSet rs = pstm.executeQuery()) {
				if (rs.next()) {
					return rs.getInt(1);
				}
				return 0;
			}
		}
	}

}
