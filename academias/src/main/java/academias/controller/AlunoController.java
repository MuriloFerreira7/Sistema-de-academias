package academias.controller;

import java.sql.SQLException;
import java.util.ArrayList;

import academias.model.Academia;
import academias.model.Aluno;
import academias.model.Dao.AlunoDAO;

public class AlunoController {
    private AlunoDAO DAOAluno;
    private PessoaController pessoaController;

    public AlunoController() {
        DAOAluno = new AlunoDAO();
        pessoaController = new PessoaController();
    }

    public void deletarAluno(Aluno aluno) {
        pessoaController.deletarPessoa(aluno.getId_Pessoa());
    }

    public void inserirAluno(Aluno aluno) {
        try {
            DAOAluno.inserirAluno(aluno);
        } catch (SQLException e) {
            System.err.println("Erro ao inserir aluno: " + e.getMessage());
        }
    }

    public Aluno buscarAluno(int id) {
        try {
            return DAOAluno.buscarAluno(id);
        } catch (SQLException e) {
            System.err.println("Erro ao buscar aluno: " + e.getMessage());
            return null;
        }
    } 

    public ArrayList<Aluno> listarAlunos(Academia academia) {
        try {
            return DAOAluno.listarAlunos(academia);
        } catch (SQLException e) {
            System.err.println("Erro ao listar Alunos por academia: " + e.getMessage());
            return null;
        }
    }

    public ArrayList<Aluno> listarAlunos() {
        try {
            return DAOAluno.listarAlunos();
        } catch (SQLException e) {
            System.err.println("Erro ao listar Alunos: " + e.getMessage());
            return null;
        }
    }
}
