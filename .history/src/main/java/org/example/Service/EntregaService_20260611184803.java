package org.example.Service;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;
import org.example.DAO.EntregaDAO;
import org.example.DAO.PedidoDAO;
import org.example.Model.Entrega;
import org.example.Enum.StatusEntrega;
import org.example.Enum.StatusPedido;

public class EntregaService {
    private final EntregaDAO entregaDAO = new EntregaDAO();
    private final PedidoDAO pedidoDAO = new PedidoDAO();

    public void atribuirPedido(int pedidoId, int motoristaId) throws SQLException {

        Entrega e = new Entrega(pedidoId, motoristaId, LocalDateTime.now(), null, StatusEntrega.EM_ROTA);
        entregaDAO.salvar(e);

    }

    public void atualizarStatus(int entregaId, StatusEntrega status) throws SQLException { 

        Timestamp dataEntrega = null;

        if (StatusEntrega.ENTREGUE == status) {

            dataEntrega = Timestamp.valueOf(LocalDateTime.now());
            int pedidoId = entregaDAO.buscarPedidoIdPorEntrega(entregaId);

            if (pedidoId != -1) {

                pedidoDAO.atualizarStatus(pedidoId, StatusPedido.ENTREGUE);

            }

        }

        entregaDAO.atualizarStatus(entregaId, status, dataEntrega);

    }

    public void excluir(int id) throws SQLException {

        entregaDAO.excluir(id);

    }

    public List<String> listarDisponiveis() throws SQLException {

        return entregaDAO.listarDisponiveis();

    }
}