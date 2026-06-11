package org.example.Service;

import java.sql.SQLException;
import org.example.DAO.MotoristaDAO;
import org.example.Model.Motorista;

public class MotoristaService {
    private final MotoristaDAO motoristaDAO = new MotoristaDAO();

    public void cadastrar(Motorista m) throws SQLException {
        motoristaDAO.salvar(m);
    }

    public boolean excluir(int id) throws SQLException {
        // Regra de negócio: Valida se o motorista possui entregas vinculadas antes de deletar
        if (motoristaDAO.temEntregas(id)) {
            return false;
        }
        motoristaDAO.excluir(id);
        return true;
    }
}