package com.autotechcare.service;

import com.autotechcare.model.Cliente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    public Cliente inserir(Cliente cliente) {
        String sql = "INSERT INTO clientes (nome, telefone) VALUES (?, ?)";
        Connection conn = DatabaseManager.getConexao();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, cliente.getNome());
            ps.setString(2, cliente.getTelefone());
            ps.executeUpdate();
            cliente.setId(DatabaseManager.obterUltimoIdGerado(conn));
            return cliente;
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao inserir cliente: " + e.getMessage(), e);
        }
    }

    public List<Cliente> listarTodos() {
        String sql = "SELECT id, nome, telefone FROM clientes ORDER BY nome";
        List<Cliente> resultado = new ArrayList<>();
        try (Statement st = DatabaseManager.getConexao().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Cliente cliente = new Cliente(rs.getString("nome"), rs.getString("telefone"));
                cliente.setId(rs.getLong("id"));
                resultado.add(cliente);
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao listar clientes: " + e.getMessage(), e);
        }
        return resultado;
    }

    public Cliente buscarPorId(long id) {
        String sql = "SELECT id, nome, telefone FROM clientes WHERE id = ?";
        try (PreparedStatement ps = DatabaseManager.getConexao().prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Cliente cliente = new Cliente(rs.getString("nome"), rs.getString("telefone"));
                    cliente.setId(rs.getLong("id"));
                    return cliente;
                }
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao buscar cliente: " + e.getMessage(), e);
        }
        return null;
    }
}
