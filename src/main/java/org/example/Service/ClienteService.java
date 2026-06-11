package org.example.Service;

import java.sql.SQLException;
import java.util.List;
import org.example.DAO.ClienteDAO;
import org.example.Model.Cliente;

public class ClienteService {
    private final ClienteDAO clienteDAO = new ClienteDAO();

    public void cadastrar(Cliente c) throws SQLException {

        clienteDAO.salvar(c);

    }

    public boolean excluir(int id) throws SQLException {

        if (clienteDAO.temPedidos(id)) {

            return false; 

        }

        clienteDAO.excluir(id);
        
        return true;

    }

    public List<String> listarDisponiveis() throws SQLException {

        return clienteDAO.listarDisponiveis();

    }
}