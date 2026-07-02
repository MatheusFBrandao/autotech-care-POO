package com.autotechcare.service;

import com.autotechcare.model.Carro;
import com.autotechcare.model.CarroBateria;
import com.autotechcare.model.CarroMotor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CarroDAO {

    public Carro inserir(long clienteId, Carro carro) {
        String sql = "INSERT INTO carros (cliente_id, tipo, modelo, placa, vida_util_meses, nivel_oleo) VALUES (?, ?, ?, ?, ?, ?)";
        Connection conn = DatabaseManager.getConexao();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, clienteId);
            ps.setString(2, carro.getTipo());
            ps.setString(3, carro.getModelo());
            ps.setString(4, carro.getPlaca());

            if (carro instanceof CarroBateria bateria) {
                ps.setInt(5, bateria.getVidaUtilMeses());
                ps.setNull(6, Types.REAL);
            } else if (carro instanceof CarroMotor motor) {
                ps.setNull(5, Types.INTEGER);
                ps.setDouble(6, motor.getNivelOleo());
            } else {
                ps.setNull(5, Types.INTEGER);
                ps.setNull(6, Types.REAL);
            }

            ps.executeUpdate();
            carro.setId(DatabaseManager.obterUltimoIdGerado(conn));
            return carro;
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao inserir veículo: " + e.getMessage(), e);
        }
    }

    public List<Carro> listarPorCliente(long clienteId) {
        String sql = "SELECT id, tipo, modelo, placa, vida_util_meses, nivel_oleo FROM carros WHERE cliente_id = ? ORDER BY modelo";
        List<Carro> resultado = new ArrayList<>();
        try (PreparedStatement ps = DatabaseManager.getConexao().prepareStatement(sql)) {
            ps.setLong(1, clienteId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    resultado.add(mapearCarro(rs));
                }
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao listar veículos: " + e.getMessage(), e);
        }
        return resultado;
    }

    public Carro buscarPorId(long id) {
        String sql = "SELECT id, tipo, modelo, placa, vida_util_meses, nivel_oleo FROM carros WHERE id = ?";
        try (PreparedStatement ps = DatabaseManager.getConexao().prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearCarro(rs);
                }
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao buscar veículo: " + e.getMessage(), e);
        }
        return null;
    }

    private Carro mapearCarro(ResultSet rs) throws SQLException {
        String tipo = rs.getString("tipo");
        Carro carro;
        if ("BATERIA".equals(tipo)) {
            carro = new CarroBateria(rs.getString("modelo"), rs.getString("placa"), rs.getInt("vida_util_meses"));
        } else {
            carro = new CarroMotor(rs.getString("modelo"), rs.getString("placa"), rs.getDouble("nivel_oleo"));
        }
        carro.setId(rs.getLong("id"));
        return carro;
    }
}
