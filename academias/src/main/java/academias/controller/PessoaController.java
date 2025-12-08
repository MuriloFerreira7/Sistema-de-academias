package academias.controller;

import java.sql.SQLException;

import academias.model.Dao.PessoaDAO;
import academias.model.Pessoa;

public class PessoaController {
    private PessoaDAO DAOPessoa;
    public PessoaController() {
        DAOPessoa = new PessoaDAO();
    }

    public void deletarPessoa(int id) {
        try {
            DAOPessoa.deletarPessoa(id);
        } catch(SQLException e) {
            System.err.println("Erro ao deletar Pessoa: " + e.getMessage());
        }
    }

    public int inserirPessoa(Pessoa pessoa) {
        try {
            pessoa.validar();
            return DAOPessoa.inserirPessoa(pessoa);
        } catch (IllegalArgumentException e) {
            System.err.println("Erro de validação: " + e.getMessage());
            return -1;
        }
    }

    public Pessoa buscarPessoa(int id) {
        try {
            Pessoa pessoa = DAOPessoa.buscarPessoa(id);
            if (pessoa == null) {
                System.err.println("Pessoa não encontrada!");
            }
            return pessoa;
        } catch (SQLException e) {
            System.out.println("Erro ao processar a busca: " + e.getMessage());
            return null;
        }
    }
}
