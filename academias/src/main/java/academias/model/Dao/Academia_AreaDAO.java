package academias.model.Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import academias.model.Academia;
import academias.model.Area;

public class Academia_AreaDAO {
    private Connection conn;

    public Academia_AreaDAO() {
        conn = ConnectionFactory.getConnection();
    }

    public boolean removerArea_Academia(int id_area, int id_academia) throws SQLException {
        String sql = "delete from academia_area where id_area = ? and id_academia = ?";
        try(PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id_area);
            stmt.setInt(2, id_academia);
            return stmt.executeUpdate() > 0;
        }
    }

    public void inserirArea_Academia(Area area, Academia academia) throws SQLException {
        String sql = "insert into academia_area(id_area, id_academia) values(?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, area.getId());
            stmt.setInt(2, academia.getId());
            stmt.executeUpdate();
        } 
    }
}
