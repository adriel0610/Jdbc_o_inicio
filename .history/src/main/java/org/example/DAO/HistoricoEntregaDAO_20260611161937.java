package org.example.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;

import org.example.ConnetionFactory.ConnectionFactory;
import org.example.Model.HistoricoEntrega;

public class HistoricoEntregaDAO {

    public void salvar(HistoricoEntrega h) throws SQLException {
        String sql = """
                INSERT INTO historico_entrega
                (entrega_id, data_evento, descricao)
                VALUES (?,?,?)
                """;

        try (Connection conn = ConnectionFactory.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, h.getEntregaId());
            stmt.setTimestamp(2, Timestamp.valueOf(h.getDataEvento()));
            stmt.setString(3, h.getDescricao());
a
            stmt.executeUpdate();
        }
    }
}