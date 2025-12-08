package academias.model.Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import academias.model.Area;
import academias.model.Exercicio;

public class ExercicioDAO {
    private Connection conn;

    public ExercicioDAO() {
        this.conn = ConnectionFactory.getConnection();
    }

    public void atualizarConjuntoMuscularAlvo(int idExercicio, String novoConjunto) {
    String sql = "UPDATE exercicio SET conjuntoMuscularAlvo = ? WHERE id = ?";

    try (PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setString(1, novoConjunto);
        stmt.setInt(2, idExercicio);
        stmt.executeUpdate();
    } catch (SQLException e) {
        throw new RuntimeException("Erro ao atualizar conjunto muscular alvo: " + e.getMessage());
    }
}

    public void removerExercicio(int id_exercicio) throws SQLException {
        String sql = "delete from exercicio where id = ?";
        try(PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id_exercicio);
            stmt.executeUpdate();
        }
    }

    public void inserirExercicio(Exercicio exercicio) throws SQLException {
        String sql = "insert into exercicio(nome, conjuntoMuscularAlvo, nivelDeDificuldade) values(?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, exercicio.getNome());
            stmt.setString(2, exercicio.getConjuntoMuscularAlvo());
            stmt.setString(3, exercicio.getNivelDedificuldade());
            stmt.executeUpdate();

            try(ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    exercicio.setId(rs.getInt(1));
                }
            }
        }
    }

    public ArrayList<Exercicio> listarExercicios(Area area) throws SQLException {
        ArrayList<Exercicio> exercicios = new ArrayList<>();
        String sql = "select id_exercicio from area_exercicio where id_area = ?";
        try(PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, area.getId());
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                exercicios.add(buscarExercicio(rs.getInt("id_exercicio")));
            }
        } 
        return exercicios;
    }

    public Exercicio buscarExercicio(int id) throws SQLException {
        String sql = "select * from exercicio e where e.id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if(rs.next()) {
                return mapearExercicio(rs);
            } else {
                return null;
            }
        } 
    }

    public ArrayList<Exercicio> listarExercicios() throws SQLException {
        ArrayList<Exercicio> exercicios = new ArrayList<>();
        String sql = "select * from exercicio";
        try(PreparedStatement stmt = conn.prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                exercicios.add(mapearExercicio(rs));
            }
        }
        return exercicios;
    }

    public Exercicio mapearExercicio(ResultSet rs) throws SQLException {
        Exercicio exercicio = new Exercicio(null, null,null);
        exercicio.setId(rs.getInt("id"));
        exercicio.setConjuntoMuscularAlvo(rs.getString("conjuntoMuscularAlvo"));
        exercicio.setNivelDeDificuldade(rs.getString("nivelDeDificuldade"));
        exercicio.setNome(rs.getString("nome"));
        return exercicio;
    }
}
