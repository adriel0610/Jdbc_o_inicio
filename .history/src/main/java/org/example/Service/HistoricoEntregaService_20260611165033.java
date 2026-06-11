package org.example.Service;

import java.sql.SQLException;
import java.time.LocalDateTime;
import org.example.DAO.HistoricoEntregaDAO;
import org.example.Model.HistoricoEntrega;

public class HistoricoEntregaService {
    private final HistoricoEntregaDAO historicoDAO = new HistoricoEntregaDAO();

    public void registrarEvento(int entregaId, String descricao) throws SQLException {

        HistoricoEntrega h = new HistoricoEntrega(entregaId, LocalDateTime.now(), descricao);
        
        historicoDAO.salvar(h);
    }
}