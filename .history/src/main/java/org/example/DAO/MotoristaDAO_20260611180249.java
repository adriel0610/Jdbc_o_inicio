package org.example.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import org.example.ConnetionFactory.ConnectionFactory;
import org.example.Model.Motorista;

public class MotoristaDAO {

    public void salvar(Motorista m) throws SQLException {
        String sql = """
                INSERT INTO Motorista 
                (nome, cnh, veiculo, cidade_base) 
                VALUES (?,?,?,?)
                """;
        try (Connection conn = ConnectionFactory.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, m.getNome());
            stmt.setString(2, m.getCnh());
            stmt.setString(3, m.getVeiculo());
            stmt.setString(4, m.getCidadeBase());
            stmt.executeUpdate();
        }
    }

    public boolean temEntregas(int id) throws SQLException {
        String sql = """
                SELECT COUNT(*) 
                FROM Entrega 
                WHERE motorista_id = ?
                """;
        try (Connection conn = ConnectionFactory.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }

    public void excluir(int id) throws SQLException {
        String sql = """
                DELETE FROM Motorista 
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
        String sql = "SELECT id, nome, veiculo FROM Motorista";
        try (Connection conn = ConnectionFactory.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                lista.add(String.format("ID: %d | Nome: %s | Veículo: %s", 
                        rs.getInt("id"), rs.getString("nome"), rs.getString("veiculo")));
            }
        }
        return lista;
    }
}