package academias.controller;

import java.sql.SQLException;

import academias.model.Academia;
import academias.model.Aluno;
import academias.model.Dao.Academia_AlunoDAO;

public class Academia_AlunoController {
    private Academia_AlunoDAO DAOa_a;

    public Academia_AlunoController() {
        DAOa_a = new Academia_AlunoDAO();
    }

    public void removerAluno_Academia(int id_aluno, int id_academia) {
        try {
            DAOa_a.removerAluno_Academia(id_aluno, id_academia);
        } catch (SQLException e) {
            System.err.println("Erro ao remover aluno de academia: " + e.getMessage());
        }
    }

    public void inserirAluno_Academia(Aluno aluno, Academia academia) {
        try {
            DAOa_a.inserirAluno_Academia(aluno, academia);
        } catch (SQLException e) {
            System.err.println("Erro ao inserir aluno em uma academia: " + e.getMessage());
        }
    }
}
