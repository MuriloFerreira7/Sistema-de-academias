package academias.model.Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import academias.model.Advertencia;
import academias.model.Aluno;

public class AdvertenciaDAO {
    private Connection conn;
    public AdvertenciaDAO() {
        conn = ConnectionFactory.getConnection();
    }

    public void removerAdvertencia(int id) throws SQLException {
        String sql = "delete from advertencia where id = ?";
        try(PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    public void inserirAdvertencia(Advertencia advertencia, int id_aluno) throws SQLException {
        String sql = "insert into advertencia(motivo, penalidade, data, id_aluno) values(?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, advertencia.getMotivo());
            stmt.setString(2, advertencia.getPenalidade());
            stmt.setString(3, advertencia.getData());
            stmt.setInt(4, id_aluno);
            stmt.executeUpdate();

            try(ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    advertencia.setId(rs.getInt(1));
                }
            }
        }
    }

    public ArrayList<Advertencia> listarAdvertencias(Aluno aluno) throws SQLException {
        ArrayList<Advertencia> advertencias = new ArrayList<>();
        String sql = "select a.id, a.motivo, a.penalidade, a.data from advertencia a where a.id_aluno = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setInt(1, aluno.getId());
            ResultSet rs = stmt.executeQuery();
            while(rs.next()) {
                advertencias.add(mapearAdvertencia(rs));
            }
        }
        return advertencias;
    }

    public Advertencia mapearAdvertencia(ResultSet rs) throws SQLException {
        Advertencia advertencia = new Advertencia(0, null, null, null);
        advertencia.setId(rs.getInt("id"));
        advertencia.setMotivo(rs.getString("motivo"));
        advertencia.setPenalidade(rs.getString("penalidade"));
        advertencia.setData(rs.getString("data"));
        return advertencia;
    }
}
