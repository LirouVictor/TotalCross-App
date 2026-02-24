package br.com.wmw.integradorfront.util;

import java.sql.SQLException;

import totalcross.db.sqlite.SQLiteUtil;
import totalcross.sql.Connection;
import totalcross.sql.Statement;
import totalcross.sys.Settings;

public class DatabaseManager {

	public static SQLiteUtil sqliteUtil;

	static {

		try {

			sqliteUtil = new SQLiteUtil(Settings.appPath, "integradorfront.db");
			Statement st = sqliteUtil.con().createStatement();
			st.execute(
					"CREATE TABLE IF NOT EXISTS cliente (\n" + "    id_local INTEGER PRIMARY KEY AUTOINCREMENT,\n"
							+ "    id_servidor INTEGER DEFAULT NULL,\n" + "    nome TEXT NOT NULL,\n"
							+ "    tipo_pessoa TEXT NOT NULL CHECK (tipo_pessoa IN ('FISICA', 'JURIDICA')),\n"
							+ "    cpf_cnpj TEXT NOT NULL UNIQUE,\n" + "    telefone TEXT NOT NULL,\n"
							+ "    email TEXT,\n" + "    status TEXT NOT NULL DEFAULT 'NOVO',\n"
							+ "    visto_na_sincronizacao INTEGER DEFAULT 0\n" + ");");

			st.execute("CREATE TABLE IF NOT EXISTS configuracao (" + "chave TEXT PRIMARY KEY, " + "valor TEXT)");

			st.close();

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static Connection getConnection() throws SQLException {
		return sqliteUtil.con();
	}
}
