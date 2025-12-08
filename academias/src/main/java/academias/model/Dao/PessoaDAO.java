package academias.model.Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import academias.model.Pessoa;

public class PessoaDAO {

    Connection conn;

    public PessoaDAO() {
        conn = ConnectionFactory.getConnection();
    }

    public boolean deletarPessoa(int id) throws SQLException {
        String sql = "delete from pessoa where id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } 
    }

    public int inserirPessoa(Pessoa pessoa) {
        String sql = "insert into pessoa(nome, cpf, rg, email, telefone, dataDeNascimento, necessidadeEspecial) values(?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, pessoa.getNome());
            stmt.setString(2, pessoa.getCpf());
            stmt.setString(3, pessoa.getRg());
            stmt.setString(4, pessoa.getEmail());
            stmt.setString(5, pessoa.getTelefone());
            stmt.setString(6, pessoa.getDataDeNascimento());
            stmt.setString(7, pessoa.getNecessidadeEspecial());
            stmt.executeUpdate();

            try(ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    pessoa.setId(rs.getInt(1));
                }
            }
        } catch (Exception e) {
            System.err.println("Erro ao inserir Pessoa no banco!");
            e.printStackTrace();
        }
        return pessoa.getId();
    }

    public Pessoa buscarPessoa(int id_pessoa) throws SQLException {
        Pessoa pessoa = new Pessoa(null, null, null, null, null, null, null);
        String sql = "select p.id, p.nome, p.cpf, p.rg, p.email, p.telefone, p.dataDeNascimento, p.NecessidadeEspecial from pessoa p where p.id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id_pessoa);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                pessoa = mapearPessoa(rs);
            } else {
                return null;
            }
        }
        return pessoa;
    }

    public Pessoa mapearPessoa(ResultSet rs) throws SQLException {
        Pessoa pessoa = new Pessoa(null, null, null, null, null, null, null);
        pessoa.setId(rs.getInt("id"));
        pessoa.setNome(rs.getString("nome"));
        pessoa.setCpf(rs.getString("cpf"));
        pessoa.setRg(rs.getString("rg"));
        pessoa.setEmail(rs.getString("email"));
        pessoa.setTelefone(rs.getString("telefone"));
        pessoa.setDataDeNascimento(rs.getString("dataDeNascimento"));
        pessoa.setNecessidadeEspecial(rs.getString("necessidadeEspecial"));
        return pessoa;
    }
}
