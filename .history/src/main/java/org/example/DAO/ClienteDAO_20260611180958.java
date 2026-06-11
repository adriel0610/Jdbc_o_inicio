package org.example.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import org.example.ConnetionFactory.ConnectionFactory;
import org.example.Model.Cliente;

public class ClienteDAO {

    public void salvar(Cliente c) throws SQLException {
        String sql = """
                INSERT INTO Cliente 
                (nome, cpf_cnpj, endereco, cidade, estado) 
                VALUES (?,?,?,?,?)
                """;
        try (Connection conn = ConnectionFactory.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, c.getNome());
            stmt.setString(2, c.getCpfCnpj());
            stmt.setString(3, c.getEndereco());
            stmt.setString(4, c.getCidade());
            stmt.setString(5, c.getEstado());
            stmt.executeUpdate();
        }
    }

    public boolean temPedidos(int id) throws SQLException {
        String sql = """
                SELECT COUNT(*) 
                FROM Pedido WHERE
                cliente_id = ?
                """;
        try (Connection conn = ConnectionFactory.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()){
                    return rs.getInt(1) > 0;
                } 
            }
        }
        return false;
    }

    public void excluir(int id) throws SQLException {
        String sql = """
                DELETE FROM Cliente 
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
        String sql = "SELECT id, nome, cpf_cnpj FROM Cliente";
        try (Connection conn = ConnectionFactory.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                lista.add(String.format("ID: %d | Nome: %s | CPF/CNPJ: %s", 
                        rs.getInt("id"), rs.getString("nome"), rs.getString("cpf_cnpj")));
            }
        }
        return lista;
    }
}