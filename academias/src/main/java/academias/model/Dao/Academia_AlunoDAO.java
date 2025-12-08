package academias.model.Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import academias.model.Academia;
import academias.model.Aluno;

public class Academia_AlunoDAO {
    private Connection conn;

    public Academia_AlunoDAO() {
        conn = ConnectionFactory.getConnection();
    }

    public boolean removerAluno_Academia(int id_aluno, int id_academia) throws SQLException {
        String sql = "delete from academia_aluno where id_aluno = ? and id_academia = ?";
        try(PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id_aluno);
            stmt.setInt(2, id_academia);
            return stmt.executeUpdate() > 0;
        }
    }

    public void inserirAluno_Academia(Aluno aluno, Academia academia) throws SQLException {
        String sql = "insert into academia_aluno(id_aluno, id_academia) values(?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, aluno.getId());
            stmt.setInt(2, academia.getId());
            stmt.executeUpdate();
        }
    }
}
