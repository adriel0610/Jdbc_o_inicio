package org.example.Service;

import java.sql.SQLException;
import java.util.List;
import org.example.DAO.PedidoDAO;
import org.example.Model.Pedido;
import org.example.Enum.StatusPedido;

public class PedidoService {
    private final PedidoDAO pedidoDAO = new PedidoDAO();

    public void criar(Pedido p) throws SQLException {

        pedidoDAO.salvar(p);

    }

    public void cancelar(int id) throws SQLException {

        pedidoDAO.atualizarStatus(id, StatusPedido.CANCELADO);

    }

    public List<String> buscarPorCpfCnpj(String cpfCnpj) throws SQLException {

        return pedidoDAO.buscarPorCpfCnpj(cpfCnpj);

    }

    public List<String> listarDisponiveis() throws SQLException {

        return pedidoDAO.listarDisponiveis();

    }
}