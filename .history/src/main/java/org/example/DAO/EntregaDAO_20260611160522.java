package org.example.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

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

            if (e.getDataEntrega() != null) {
                stmt.setTimestamp(4, Timestamp.valueOf(e.getDataEntrega()));
            } else {
                stmt.setTimestamp(4, null);
            }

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
}