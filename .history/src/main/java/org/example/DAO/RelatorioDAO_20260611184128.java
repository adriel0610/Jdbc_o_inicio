package org.example.DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import org.example.ConnetionFactory.ConnectionFactory;

public class RelatorioDAO {

    public List<String> listarEntregasComDetalhes() throws SQLException {

        List<String> lista = new ArrayList<>();
        String sql = """
                SELECT e.id AS ent_id, p.id AS ped_id, c.nome AS cli_nome, m.nome AS mot_nome, e.status AS ent_status
                FROM Entrega e
                JOIN Pedido p ON e.pedido_id = p.id
                JOIN Cliente c ON p.cliente_id = c.id
                JOIN Motorista m ON e.motorista_id = m.id
                """;

        try (Connection conn = ConnectionFactory.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                lista.add(String.format("Entrega ID: %d | Pedido ID: %d | Cliente: %s | Motorista: %s | Status: %s",
                        rs.getInt("ent_id"), rs.getInt("ped_id"), rs.getString("cli_nome"), rs.getString("mot_nome"), rs.getString("ent_status")));

            }

        }

        return lista;

    }

    public List<String> totalEntregasPorMotorista() throws SQLException {

        List<String> lista = new ArrayList<>();
        String sql = """
                SELECT m.nome, COUNT(e.id) AS total
                FROM Motorista m
                LEFT JOIN Entrega e ON m.id = e.motorista_id
                GROUP BY m.id, m.nome
                """;

        try (Connection conn = ConnectionFactory.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                lista.add(String.format("Motorista: %s | Total de Entregas: %d", rs.getString("nome"), rs.getInt("total")));

            }

        }

        return lista;

    }

    public List<String> clientesComMaiorVolume() throws SQLException {

        List<String> lista = new ArrayList<>();
        String sql = """
                SELECT c.nome, SUM(p.volume_m3) AS volume_total
                FROM Cliente c
                JOIN Pedido p ON c.id = p.cliente_id
                WHERE p.status = 'ENTREGUE'
                GROUP BY c.id, c.nome
                ORDER BY volume_total DESC
                """;

        try (Connection conn = ConnectionFactory.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                lista.add(String.format("Cliente: %s | Volume Entregue: %.2f m³", rs.getString("nome"), rs.getDouble("volume_total")));

            }

        }

        return lista;

    }

    public List<String> pedidosPendentesPorEstado() throws SQLException {

        List<String> lista = new ArrayList<>();
        String sql = """
                SELECT c.estado, COUNT(p.id) AS total_pendentes
                FROM Cliente c
                JOIN Pedido p ON c.id = p.cliente_id
                WHERE p.status = 'PENDENTE'
                GROUP BY c.estado
                """;

        try (Connection conn = ConnectionFactory.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                lista.add(String.format("Estado: %s | Pedidos Pendentes: %d", rs.getString("estado"), rs.getInt("total_pendentes")));

            }

        }

        return lista;

    }

    public List<String> entregasAtrasadasPorCidade() throws SQLException {

        List<String> lista = new ArrayList<>();
        String sql = """
                SELECT c.cidade, COUNT(e.id) AS total_atrasadas
                FROM Entrega e
                JOIN Pedido p ON e.pedido_id = p.id
                JOIN Cliente c ON p.cliente_id = c.id
                WHERE e.status = 'ATRASADA'
                GROUP BY c.cidade
                """;

        try (Connection conn = ConnectionFactory.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                lista.add(String.format("Cidade: %s | Entregas Atrasadas: %d", rs.getString("cidade"), rs.getInt("total_atrasadas")));

            }

        }

        return lista;

    }
}