package org.example.Service;

import java.sql.SQLException;
import java.util.List;
import org.example.DAO.MotoristaDAO;
import org.example.Model.Motorista;

public class MotoristaService {
    private final MotoristaDAO motoristaDAO = new MotoristaDAO();

    public void cadastrar(Motorista m) throws SQLException {

        motoristaDAO.salvar(m);

    }

    public boolean excluir(int id) throws SQLException {

        if (motoristaDAO.temEntregas(id)) {

            return false;

        }

        motoristaDAO.excluir(id);
        return true;

    }

    public List<String> listarDisponiveis() throws SQLException {

        return motoristaDAO.listarDisponiveis();

    }
}