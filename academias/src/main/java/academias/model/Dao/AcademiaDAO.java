package academias.model.Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import academias.model.Academia;

public class AcademiaDAO {

    private Connection conn;

    public AcademiaDAO() {
        this.conn = ConnectionFactory.getConnection();
    }

    public void atualizarNomeAcademia(int id, String novoNome) {
        String sql = "UPDATE academia SET nome = ? WHERE id = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, novoNome);
            stmt.setInt(2, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar nome da academia: " + e.getMessage());
        }
    }

    public void removerAcademia(int id) throws SQLException {
        String sql = "delete from academia where id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    public void InserirAcademia(Academia academia) throws SQLException {
        String sql = "insert into academia(nome, endereco, horarioDeFuncionamento) values(?,?,?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, academia.getNome());
            stmt.setString(2, academia.getEndereco());
            stmt.setString(3, academia.getHorarioDeFuncionamento());
            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    academia.setId(rs.getInt(1));
                }
            }
        } catch (Exception e) {
            System.err.println("Erro ao salvar academia no Banco!");
        }
    }

    public ArrayList<Academia> listarAcademias() throws SQLException {
        ArrayList<Academia> academias = new ArrayList<>();
        String sql = "select * from academia";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                academias.add(mapearAcademia(rs));
            }
        }
        return academias;
    }

    public Academia mapearAcademia(ResultSet rs) throws SQLException {
        AlunoDAO daoAluno = new AlunoDAO();
        FuncionarioDAO daoFuncionario = new FuncionarioDAO();
        AreaDAO daoArea = new AreaDAO();
        Academia academia = new Academia(null, null, null, null, null, null);
        academia.setId(rs.getInt("id"));
        academia.setNome(rs.getString("nome"));
        academia.setHorarioDeFuncionamento(rs.getString("horarioDeFuncionamento"));
        academia.setEndereco(rs.getString("endereco"));
        academia.setFuncionarios(daoFuncionario.listarFuncionarios(academia));
        academia.setAlunos(daoAluno.listarAlunos(academia));
        academia.setAreas(daoArea.listarAreas(academia));
        return academia;
    }
}
