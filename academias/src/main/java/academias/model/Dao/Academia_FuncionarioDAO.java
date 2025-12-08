package academias.model.Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import academias.model.Academia;
import academias.model.Funcionario;

public class Academia_FuncionarioDAO {
    private Connection conn;

    public Academia_FuncionarioDAO() {
        conn = ConnectionFactory.getConnection();
    }

    public boolean removerFuncionario_Academia(int id_funcionario, int id_academia) throws SQLException {
        String sql = "delete from academia_funcionario where id_funcionario = ? and id_academia = ?";
        try(PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id_funcionario);
            stmt.setInt(2, id_academia);
            return stmt.executeUpdate() > 0;
        }
    }

    public void inserirFuncionario_Academia(Funcionario funcionario, Academia academia) throws SQLException {
        String sql = "insert into academia_funcionario(id_funcionario, id_academia) values(?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, funcionario.getId());
            stmt.setInt(2, academia.getId());
            stmt.executeUpdate();
        }
    }
}
