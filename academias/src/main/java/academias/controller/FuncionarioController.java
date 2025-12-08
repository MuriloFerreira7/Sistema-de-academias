package academias.controller;

import java.sql.SQLException;
import java.util.ArrayList;

import academias.model.Academia;
import academias.model.Dao.FuncionarioDAO;
import academias.model.Funcionario;

public class FuncionarioController {
    private FuncionarioDAO daoFuncionario;
    private PessoaController pessoaController;
    
    public FuncionarioController() {
        daoFuncionario = new FuncionarioDAO();
        pessoaController = new PessoaController();
    }
    
    public void deletarFuncionario(Funcionario funcionario) {
        pessoaController.deletarPessoa(funcionario.getId_pessoa());
    }

    public Funcionario buscarFuncionario(int id) {
        try {
            return daoFuncionario.buscarFuncionario(id);
        } catch (SQLException e) {
            System.err.println("Erro ao buscar Funcionario: " + e.getMessage());
            return new Funcionario(null, null, null, null, null, null, null, null, null, null);
        }
    }

    public ArrayList<Funcionario> listarFuncionarios(Academia academia) {
        try {
            return daoFuncionario.listarFuncionarios(academia);
        } catch (SQLException e) {
            System.err.println("Erro ao listar funcionarios por academia: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public ArrayList<Funcionario> listarFuncionarios() {
        try {
            return daoFuncionario.listarFuncionarios();
        } catch (SQLException e) {
            System.err.println("Erro ao listar funcionarios: " + e.getMessage());
            return null;
        }
    }

    public boolean inserirFuncionario(Funcionario funcionario) {
        try {
            daoFuncionario.inserirFuncionario(funcionario);
            return true;
        } catch (SQLException e) {
            System.err.println("Erro ao inserir Funcionario: " + e.getMessage());
            return false;
        }
    }
}
