package org.example.DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import org.example.ConnetionFactory.ConnectionFactory;
import org.example.Model.Pedido;

public class PedidoDAO {

    public void salvar(Pedido p) throws SQLException {
        String sql = """
                INSERT INTO Pedido 
                (cliente_id, data_pedido, volume_m3, peso_kg, status) 
                VALUES (?,?,?,?,?)
                """;
        try (Connection conn = ConnectionFactory.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, p.getClienteId());
            stmt.setTimestamp(2, Timestamp.valueOf(p.getDataPedido()));
            stmt.setDouble(3, p.getVolumeM3());
            stmt.setDouble(4, p.getPesoKg());
            stmt.setString(5, p.getStatus());
            stmt.executeUpdate();
        }
    }

    public void atualizarStatus(int id, String status) throws SQLException {
        String sql = """
                UPDATE Pedido 
                SET status = ? 
                WHERE id = ?
                """;
        try (Connection conn = ConnectionFactory.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, status);
            stmt.setInt(2, id);
            stmt.executeUpdate();
        }
    }

    public List<String> buscarPorCpfCnpj(String cpfCnpj) throws SQLException {
        List<String> resultados = new ArrayList<>();
        String sql = """
                SELECT p.id, p.data_pedido, p.volume_m3, p.peso_kg, p.status, c.nome 
                FROM Pedido p
                JOIN Cliente c ON p.cliente_id = c.id
                WHERE c.cpf_cnpj = ?
                """;
        try (Connection conn = ConnectionFactory.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, cpfCnpj);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    resultados.add(String.format("ID Pedido: %d | Cliente: %s | Data: %s | Vol: %.2f m³ | Peso: %.2f kg | Status: %s",
                    
                            rs.getInt("id"), rs.getString("nome"), rs.getTimestamp("data_pedido").toLocalDateTime(),
                            rs.getDouble("volume_m3"), rs.getDouble("peso_kg"), rs.getString("status")));
                }
            }
        }
        return resultados;
    }

    public List<String> listarDisponiveis() throws SQLException {
        List<String> lista = new ArrayList<>();
        String sql = "SELECT id, cliente_id, status FROM Pedido";
        try (Connection conn = ConnectionFactory.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                lista.add(String.format("ID Pedido: %d | ID Cliente: %d | Status: %s", 
                        rs.getInt("id"), rs.getInt("cliente_id"), rs.getString("status")));
            }
        }
        return lista;
    }
}