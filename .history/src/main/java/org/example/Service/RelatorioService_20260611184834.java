package org.example.Service;

import java.sql.SQLException;
import java.util.List;
import org.example.DAO.RelatorioDAO;

public class RelatorioService {
    private final RelatorioDAO relatorioDAO = new RelatorioDAO();

    public List<String> listarTodasEntregas() throws SQLException {

        return relatorioDAO.listarEntregasComDetalhes();

    }

    public List<String> totalEntregasPorMotorista() throws SQLException {

        return relatorioDAO.totalEntregasPorMotorista();

    }

    public List<String> clientesComMaiorVolume() throws SQLException {

        return relatorioDAO.clientesComMaiorVolume();

    }

    public List<String> pedidosPendentesPorEstado() throws SQLException {

        return relatorioDAO.pedidosPendentesPorEstado();

    }

    public List<String> entregasAtrasadasPorCidade() throws SQLException {

        return relatorioDAO.entregasAtrasadasPorCidade();

    }
}