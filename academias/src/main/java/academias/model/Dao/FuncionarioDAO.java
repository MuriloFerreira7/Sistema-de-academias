package academias.model.Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import academias.controller.PessoaController;
import academias.model.Academia;
import academias.model.Funcionario;
import academias.model.Pessoa;

public class FuncionarioDAO {

    private Connection conn;

    public FuncionarioDAO() {
        conn = ConnectionFactory.getConnection();
    }

    public boolean deletarFuncionario(int id_funcionario) throws SQLException {
        String sql = "delete from funcionario where id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id_funcionario);

            return stmt.executeUpdate() > 0;
        } 
    }

    public void inserirFuncionario(Funcionario funcionario) throws SQLException {
        Pessoa pessoa = new Pessoa(funcionario.getNome(), funcionario.getCpf(), funcionario.getRg(), funcionario.getEmail(), funcionario.getTelefone(), funcionario.getDataDeNascimento(), funcionario.getNecessidadeEspecial());
        PessoaController controllerPessoa = new PessoaController();
        int id_pessoa = controllerPessoa.inserirPessoa(pessoa);
        String sql = "insert into funcionario(id_pessoa, areaAtuacao, salario) values(?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, id_pessoa);
            stmt.setString(2, funcionario.getAreaAtuacao());
            stmt.setString(3, funcionario.getSalario());
            stmt.executeUpdate();

            try(ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    funcionario.setId(rs.getInt(1));
                    funcionario.setId_pessoa(id_pessoa);
                }
            }
        }
    }

    public ArrayList<Funcionario> listarFuncionarios(Academia academia) throws SQLException {
        ArrayList<Funcionario> funcionarios = new ArrayList<>();
        String sql = "select id_funcionario from academia_funcionario where id_academia = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, academia.getId());
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                funcionarios.add(buscarFuncionario(rs.getInt("id_funcionario")));
            }
        } 
        return funcionarios;
    }

    public Funcionario buscarFuncionario(int id) throws SQLException {
        String sql = "select * from funcionario where id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapearFuncionario(rs);
            } else {
                return null;
            }
        }
    }

    public ArrayList<Funcionario> listarFuncionarios() throws SQLException {
        ArrayList<Funcionario> funcionarios = new ArrayList<>();
        String sql = "select * from funcionario";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                funcionarios.add(mapearFuncionario(rs));
            }
        }
        return funcionarios;
    }

    public Funcionario mapearFuncionario(ResultSet rs) throws SQLException {
        Funcionario funcionario = new Funcionario(null, null, null, null, null, null, null, null, null, null);
        PessoaDAO daoP = new PessoaDAO();
        Pessoa pessoa = daoP.buscarPessoa(rs.getInt("id_pessoa"));
        funcionario.setId(rs.getInt("id"));
        funcionario.setNome(pessoa.getNome());
        funcionario.setCpf(pessoa.getCpf());
        funcionario.setRg(pessoa.getRg());
        funcionario.setEmail(pessoa.getEmail());
        funcionario.setTelefone(pessoa.getTelefone());
        funcionario.setDataDeNascimento(pessoa.getDataDeNascimento());
        funcionario.setAreaAtuacao(rs.getString("areaAtuacao"));
        funcionario.setNecessidadeEspecial(pessoa.getNecessidadeEspecial());
        funcionario.setSalario(rs.getString("salario"));
        funcionario.setId_pessoa(pessoa.getId());
        return funcionario;
    }
}
