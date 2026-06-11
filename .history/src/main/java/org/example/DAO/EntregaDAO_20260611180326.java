package org.example.DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import org.example.ConnetionFactory.ConnectionFactory;
import org.example.Model.Entrega;

public class EntregaDAO {

    public void salvar(Entrega e) throws SQLException {
        String sql = """
                INSERT INTO Entrega 
                (pedido_id, motorista_id, data_saida, data_entrega, status) 
                VALUES (?,?,?,?,?)
                """;
        try (Connection conn = ConnectionFactory.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, e.getPedidoId());
            stmt.setInt(2, e.getMotoristaId());
            stmt.setTimestamp(3, Timestamp.valueOf(e.getDataSaida()));
            stmt.setTimestamp(4, e.getDataEntrega() != null ? Timestamp.valueOf(e.getDataEntrega()) : null);
            stmt.setString(5, e.getStatus());
            stmt.executeUpdate();
        }
    }

    public void atualizarStatus(int id, String status, Timestamp dataEntrega) throws SQLException {
        String sql = """
                UPDATE Entrega 
                SET status = ?, data_entrega = ? 
                WHERE id = ?
                """;
        try (Connection conn = ConnectionFactory.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, status);
            stmt.setTimestamp(2, dataEntrega);
            stmt.setInt(3, id);
            stmt.executeUpdate();
        }
    }

    public int buscarPedidoIdPorEntrega(int entregaId) throws SQLException {
        String sql = """
                SELECT pedido_id 
                FROM Entrega 
                WHERE id = ?
                """;
        try (Connection conn = ConnectionFactory.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, entregaId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("pedido_id");
                }
            }
        }
        return -1;
    }

    public void excluir(int id) throws SQLException {
        String sql = """
                DELETE FROM Entrega 
                WHERE id = ?
                """;
        try (Connection conn = ConnectionFactory.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    public List<String> listarDisponiveis() throws SQLException {
        List<String> lista = new ArrayList<>();
        String sql = "SELECT id, pedido_id, status FROM Entrega";
        try (Connection conn = ConnectionFactory.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                lista.add(String.format("ID Entrega: %d | ID Pedido: %d | Status: %s", 
                        rs.getInt("id"), rs.getInt("pedido_id"), rs.getString("status")));
            }
        }
        return lista;
    }
}