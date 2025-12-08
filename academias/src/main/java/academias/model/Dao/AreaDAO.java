package academias.model.Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import academias.model.Academia;
import academias.model.Area;

public class AreaDAO {
    Connection conn;

    public AreaDAO() {
        conn = ConnectionFactory.getConnection();
    }

    public void removerArea(int id) throws SQLException {
        String sql = "delete from area where id = ?";
        try(PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    public void inserirArea(Area area) throws SQLException {
        String sql = "insert into area(nome) values(?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, area.getNome());
            stmt.executeUpdate();

            try(ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    area.setId(rs.getInt(1));
                }
            }
        }
    }

    public ArrayList<Area> listarAreas(Academia academia) throws SQLException {
        ArrayList<Area> areas = new ArrayList<>();
        String sql = "select id_area from academia_area where id_academia = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setInt(1, academia.getId());
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                areas.add(buscarArea(rs.getInt("id_area")));
            }
        }
        return areas;
    }

    public Area buscarArea(int id) throws SQLException {
        String sql = "select * from area where id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapearArea(rs);
            } else {
                return null;
            }
        }
    }

    public ArrayList<Area> listarAreas() throws SQLException {
        ArrayList<Area> areas = new ArrayList<>();
        String sql = "select a.id, a.nome from area a";
        try(PreparedStatement stmt = conn.prepareStatement(sql)){
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                areas.add(mapearArea(rs));
            }
        }
        return areas;
    }

    public Area mapearArea(ResultSet rs) throws SQLException {
        ExercicioDAO daoE = new ExercicioDAO();
        Area area = new Area(null, null);
        area.setId(rs.getInt("id"));
        area.setNome(rs.getString("nome"));
        area.setExercicios(daoE.listarExercicios(area));
        return area;
    }
}
