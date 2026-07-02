package com.autotechcare.service;

import com.autotechcare.model.Carro;
import com.autotechcare.model.HistoricoManutencao;

import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class HistoricoDAO {

    private static final SimpleDateFormat FORMATO_BANCO = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");

    public HistoricoManutencao inserir(HistoricoManutencao historico) {
        String sql = "INSERT INTO historico (carro_id, data_registro, descricao, criticidade, categoria) VALUES (?, ?, ?, ?, ?)";
        Connection conn = DatabaseManager.getConexao();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, historico.getCarro().getId());
            ps.setString(2, FORMATO_BANCO.format(historico.getData()));
            ps.setString(3, historico.getDescricao());
            ps.setString(4, historico.getCriticidade());
            ps.setString(5, historico.getCategoria());
            ps.executeUpdate();
            historico.setId(DatabaseManager.obterUltimoIdGerado(conn));
            return historico;
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao registrar histórico: " + e.getMessage(), e);
        }
    }

    public List<HistoricoManutencao> listarPorCarro(Carro carro) {
        String sql = "SELECT id, data_registro, descricao, criticidade, categoria FROM historico WHERE carro_id = ? ORDER BY data_registro DESC";
        List<HistoricoManutencao> resultado = new ArrayList<>();
        try (PreparedStatement ps = DatabaseManager.getConexao().prepareStatement(sql)) {
            ps.setLong(1, carro.getId());
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    resultado.add(mapear(rs, carro));
                }
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao listar histórico: " + e.getMessage(), e);
        }
        return resultado;
    }

    public List<HistoricoManutencao> listarPorCliente(long clienteId) {
        String sql = """
            SELECT h.id, h.data_registro, h.descricao, h.criticidade, h.categoria,
                   c.id AS carro_id, c.tipo, c.modelo, c.placa, c.vida_util_meses, c.nivel_oleo
            FROM historico h
            JOIN carros c ON c.id = h.carro_id
            WHERE c.cliente_id = ?
            ORDER BY h.data_registro DESC
        """;
        List<HistoricoManutencao> resultado = new ArrayList<>();
        try (PreparedStatement ps = DatabaseManager.getConexao().prepareStatement(sql)) {
            ps.setLong(1, clienteId);
            try (ResultSet rs = ps.executeQuery()) {
                CarroDAO carroDAO = new CarroDAO();
                while (rs.next()) {
                    Carro carro = carroDAO.buscarPorId(rs.getLong("carro_id"));
                    resultado.add(mapear(rs, carro));
                }
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao listar histórico do cliente: " + e.getMessage(), e);
        }
        return resultado;
    }

    /**
     * Retorna o diagnóstico mais recente do cliente (qualquer veículo),
     * usado pelo MarketplaceService para decidir quais produtos destacar.
     * Retorna {@code null} se o cliente ainda não possui histórico.
     */
    public HistoricoManutencao buscarUltimoPorCliente(long clienteId) {
        List<HistoricoManutencao> todos = listarPorCliente(clienteId);
        return todos.isEmpty() ? null : todos.get(0);
    }

    private HistoricoManutencao mapear(ResultSet rs, Carro carro) throws SQLException {
        Date data;
        try {
            data = FORMATO_BANCO.parse(rs.getString("data_registro"));
        } catch (Exception e) {
            data = new Date();
        }
        HistoricoManutencao historico = new HistoricoManutencao(
            data,
            rs.getString("descricao"),
            carro,
            rs.getString("criticidade"),
            rs.getString("categoria")
        );
        historico.setId(rs.getLong("id"));
        return historico;
    }
}
