package academias.controller;

import java.sql.SQLException;

import academias.model.Academia;
import academias.model.Dao.Academia_FuncionarioDAO;
import academias.model.Funcionario;

public class Academia_FuncionarioController {
    private Academia_FuncionarioDAO DAOa_f;

    public Academia_FuncionarioController() {
        DAOa_f = new Academia_FuncionarioDAO();
    }

    public void removerFuncionario_Academia(int id_funcionario, int id_academia) {
        try {
            DAOa_f.removerFuncionario_Academia(id_funcionario, id_academia);
        } catch (SQLException e) {
            System.err.println("Erro ao remover funcionario de academia: " + e.getMessage());
        }
    }

    public void inserirFuncionario_Academia(Funcionario f, Academia a) {
        try {
            DAOa_f.inserirFuncionario_Academia(f, a);
        } catch (SQLException e) {
            System.err.println("Erro ao inserir Funcionario em academia: " + e.getMessage());
        }
    }
}
