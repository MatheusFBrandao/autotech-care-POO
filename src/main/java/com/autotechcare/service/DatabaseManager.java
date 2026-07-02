package com.autotechcare.service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Responsável por abrir a conexão única com o banco SQLite local
 * (autotech.db, criado no diretório de execução da aplicação) e garantir
 * que o schema relacional exista antes de qualquer DAO ser utilizado.
 */
public final class DatabaseManager {

    private static final String URL = "jdbc:sqlite:autotech.db";
    private static Connection conexao;

    static {
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException("Driver SQLite (org.xerial:sqlite-jdbc) não encontrado no classpath.", e);
        }
    }

    private DatabaseManager() {
    }

    public static synchronized Connection getConexao() {
        try {
            if (conexao == null || conexao.isClosed()) {
                conexao = DriverManager.getConnection(URL);
                inicializarSchema(conexao);
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Não foi possível conectar ao banco SQLite: " + e.getMessage(), e);
        }
        return conexao;
    }

    private static void inicializarSchema(Connection conn) throws SQLException {
        try (Statement st = conn.createStatement()) {
            st.execute("""
                CREATE TABLE IF NOT EXISTS clientes (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nome TEXT NOT NULL,
                    telefone TEXT NOT NULL
                )
            """);

            st.execute("""
                CREATE TABLE IF NOT EXISTS carros (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    cliente_id INTEGER NOT NULL,
                    tipo TEXT NOT NULL,
                    modelo TEXT NOT NULL,
                    placa TEXT NOT NULL,
                    vida_util_meses INTEGER,
                    nivel_oleo REAL,
                    FOREIGN KEY (cliente_id) REFERENCES clientes(id)
                )
            """);

            st.execute("""
                CREATE TABLE IF NOT EXISTS historico (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    carro_id INTEGER NOT NULL,
                    data_registro TEXT NOT NULL,
                    descricao TEXT NOT NULL,
                    criticidade TEXT NOT NULL,
                    categoria TEXT NOT NULL,
                    FOREIGN KEY (carro_id) REFERENCES carros(id)
                )
            """);
        }
    }

    public static synchronized void encerrar() {
        try {
            if (conexao != null && !conexao.isClosed()) {
                conexao.close();
            }
        } catch (SQLException ignored) {
            // Encerramento best-effort: não há ação útil a tomar se o fechamento falhar.
        }
    }

    /**
     * Recupera o id da última linha inserida na conexão atual via
     * {@code last_insert_rowid()}. Evita depender de {@code getGeneratedKeys()},
     * cujo suporte varia entre builds/distribuições do driver SQLite JDBC.
     */
    public static long obterUltimoIdGerado(Connection conn) throws SQLException {
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT last_insert_rowid()")) {
            return rs.next() ? rs.getLong(1) : -1;
        }
    }
}
