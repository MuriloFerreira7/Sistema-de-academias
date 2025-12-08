package academias.model.Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import academias.controller.PessoaController;
import academias.model.Academia;
import academias.model.Aluno;
import academias.model.Pessoa;

public class AlunoDAO {
    private Connection conn;

    public AlunoDAO() {
        conn = ConnectionFactory.getConnection();
    }

    public boolean removerAluno(int id_aluno) throws SQLException {
        String sql = "delete from aluno where id = ?";
        try(PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id_aluno);
            return stmt.executeUpdate() > 0;
        }
    }

    public void inserirAluno(Aluno aluno) throws SQLException {
        Pessoa pessoa = new Pessoa(aluno.getNome(), aluno.getCpf(), aluno.getRg(), aluno.getEmail(), aluno.getTelefone(), aluno.getDataDeNascimento(), aluno.getNecessidadeEspecial());
        PessoaController controllerPessoa = new PessoaController();
        int pessoa_id = controllerPessoa.inserirPessoa(pessoa);
        String sql = "insert into aluno(id_pessoa, objetivo) values(?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, pessoa_id);
            stmt.setString(2, aluno.getObjetivo());
            stmt.executeUpdate();

            try(ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    aluno.setId(rs.getInt(1));
                    aluno.setId_Pessoa(pessoa_id);
                }
            }
        }
    }

    public ArrayList<Aluno> listarAlunos(Academia academia) throws SQLException {
        ArrayList<Aluno> alunos = new ArrayList<>();
        String sql = "select id_aluno from academia_aluno where id_academia = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setInt(1, academia.getId());
            ResultSet rs = stmt.executeQuery();
            while(rs.next()) {
                alunos.add(buscarAluno(rs.getInt("id_aluno")));
            }
        } 
        if (alunos.isEmpty()) return null;
        return alunos;
    }

    public Aluno buscarAluno(int id) throws SQLException {
        String sql = "select * from aluno where id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapearAluno(rs);
            } else {
                return null;
            }
        }
    }

    public ArrayList<Aluno> listarAlunos() throws SQLException {
        ArrayList<Aluno> alunos = new ArrayList<>();
        String sql = "select a.id, a.id_pessoa, a.objetivo from aluno a";
        try(PreparedStatement stmt = conn.prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();
            while(rs.next()) {
                alunos.add(mapearAluno(rs));
            }
        }
        return alunos;
    }

    public Aluno mapearAluno(ResultSet rs) throws SQLException {
        PessoaDAO daoP = new PessoaDAO();
        AdvertenciaDAO daoAdv = new AdvertenciaDAO();
        AvaliacaoFisicaDAO daoAv = new AvaliacaoFisicaDAO();
        Pessoa pessoa = daoP.buscarPessoa(rs.getInt("id_pessoa"));
        Aluno aluno = new Aluno(pessoa.getNome(), pessoa.getCpf(), pessoa.getRg(), pessoa.getEmail(), pessoa.getTelefone(), pessoa.getDataDeNascimento(), null, pessoa.getNecessidadeEspecial());
        aluno.setId(rs.getInt("id"));
        aluno.setObjetivo(rs.getString("objetivo"));
        aluno.setAdvertencias(daoAdv.listarAdvertencias(aluno));
        aluno.setAvaliacoesFisicas(daoAv.listarAvaliacoesFisicas(aluno));
        aluno.setId_Pessoa(pessoa.getId());
        return aluno;
    }
}
