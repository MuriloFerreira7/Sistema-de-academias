package academias.controller;

import java.sql.SQLException;
import java.util.ArrayList;

import academias.model.Aluno;
import academias.model.AvaliacaoFisica;
import academias.model.Dao.AvaliacaoFisicaDAO;

public class AvaliacaoFisicaController {
    private AvaliacaoFisicaDAO DAOa;

    public AvaliacaoFisicaController() {
        DAOa = new AvaliacaoFisicaDAO();
    }

    public void removerAvaliacaoFisica(int id) {
        try {
            DAOa.removerAvaliacaoFisica(id);
        } catch (SQLException e) {
            System.err.println("erro ao remover avaliação física: " + e.getMessage());
        }
    }

    public void inserirAvaliacaoFisica(AvaliacaoFisica a, int id_aluno) {
        try {
            DAOa.inserirAvaliacaoFisica(a, id_aluno);
        } catch (SQLException e) {
            System.err.println("Erro ao inserir avaliação física no banco: " + e.getMessage());
        }
    }

    public ArrayList<AvaliacaoFisica> listarAvaliacaoFisicas(Aluno aluno) {
        try {
            return DAOa.listarAvaliacoesFisicas(aluno);
        } catch (SQLException e) {
            System.err.println("Erro ao listar avaliações físicas por aluno: " + e.getMessage());
            return null;
        }
    }
}
