package org.example.Service;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import org.example.DAO.EntregaDAO;
import org.example.DAO.PedidoDAO;
import org.example.Model.Entrega;

public class EntregaService {
    private final EntregaDAO entregaDAO = new EntregaDAO();
    private final PedidoDAO pedidoDAO = new PedidoDAO(); // Injetado para resolver a regra em cascata

    public void atribuirPedido(int pedidoId, int motoristaId) throws SQLException {
        Entrega e = new Entrega(pedidoId, motoristaId, LocalDateTime.now(), null, "EM_ROTA");
        entregaDAO.salvar(e);
    }

    public void atualizarStatus(int entregaId, String status) throws SQLException {
        Timestamp dataEntrega = null;
        if ("ENTREGUE".equals(status)) {
            dataEntrega = Timestamp.valueOf(LocalDateTime.now());
            
            // Regra de negócio em Cascata: Se a entrega foi concluída, atualiza o Pedido para ENTREGUE
            int pedidoId = entregaDAO.buscarPedidoIdPorEntrega(entregaId);
            if (pedidoId != -1) {
                pedidoDAO.atualizarStatus(pedidoId, "ENTREGUE");
            }
        }
        entregaDAO.atualizarStatus(entregaId, status, dataEntrega);
    }

    public void excluir(int id) throws SQLException {
        entregaDAO.excluir(id);
    }
}