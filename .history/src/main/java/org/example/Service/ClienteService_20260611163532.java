package org.example.Service;

import java.sql.SQLException;
import org.example.DAO.ClienteDAO;
import org.example.Model.Cliente;

public class ClienteService {
    private final ClienteDAO clienteDAO = new ClienteDAO();

    public void cadastrar(Cliente c) throws SQLException {
        clienteDAO.salvar(c);
    }

    public boolean excluir(int id) throws SQLException {
        // Regra de negócio: Valida se o cliente possui dependências antes de deletar
        if (clienteDAO.temPedidos(id)) {
            return false; 
        }
        clienteDAO.excluir(id);
        return true;
    }
}