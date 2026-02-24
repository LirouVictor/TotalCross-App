package br.com.wmw.integradorfront.dao;

import java.sql.SQLException;

import br.com.wmw.integradorfront.util.DatabaseManager;
import totalcross.sql.Connection;
import totalcross.sql.PreparedStatement;
import totalcross.sql.ResultSet;

public class ConfiguracaoDao {

	public void salvar(String chave, String valor) throws SQLException {
		String sql = "REPLACE INTO configuracao (chave, valor) VALUES (?, ?)";

		try (Connection conn = DatabaseManager.getConnection(); PreparedStatement pstm = conn.prepareStatement(sql)) {

			pstm.setString(1, chave);
			pstm.setString(2, valor);
			pstm.executeUpdate();
		}
	}

	public String buscar(String chave) throws SQLException {
		String sql = "SELECT valor FROM configuracao WHERE chave = ?";

		try (Connection conn = DatabaseManager.getConnection(); PreparedStatement pstm = conn.prepareStatement(sql)) {

			pstm.setString(1, chave);

			try (ResultSet rs = pstm.executeQuery()) {
				if (rs.next()) {
					return rs.getString(1);
				}
			}
		}
		return null;
	}

}
