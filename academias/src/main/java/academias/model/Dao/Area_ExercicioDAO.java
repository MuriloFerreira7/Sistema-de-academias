package academias.model.Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import academias.model.Area;
import academias.model.Exercicio;

public class Area_ExercicioDAO {
    private Connection conn;

    public Area_ExercicioDAO() {
        conn = ConnectionFactory.getConnection();
    }

    public void removerExercicio_Area(int id_exercicio, int id_area) throws SQLException {
        String sql = "delete from area_exercicio where id_exercicio = ? and id_area = ?";
        try(PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id_exercicio);
            stmt.setInt(2, id_area);
            stmt.executeUpdate();
        }
    }

    public void inserirExercicio_Area(Exercicio exercicio, Area area) throws SQLException {
        String sql = "insert into area_exercicio(id_exercicio, id_area) values(?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, exercicio.getId());
            stmt.setInt(2, area.getId());
            stmt.executeUpdate();
        }
    }
}
