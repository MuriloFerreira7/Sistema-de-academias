package academias.model.Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import academias.model.Aluno;
import academias.model.AvaliacaoFisica;

public class AvaliacaoFisicaDAO {

    Connection conn;

    public AvaliacaoFisicaDAO() {
        conn = ConnectionFactory.getConnection();
    }

    public void removerAvaliacaoFisica(int id) throws SQLException {
        String sql = "delete from avaliacaoFisica where id = ?";
        try(PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    public void inserirAvaliacaoFisica(AvaliacaoFisica avaliacaoFisica, int id_aluno) throws SQLException {
        String sql = "insert into avaliacaofisica(id_aluno, bracoEsquerdo, bracoDireito, pernaEsquerda, pernaDireita, cintura, abdomen, busto, pescoco, gorduraCorporal, bancoDeWells, altura, peso) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, id_aluno);
            stmt.setString(2, avaliacaoFisica.getBracoEsquerdo());
            stmt.setString(3, avaliacaoFisica.getBracoDireito());
            stmt.setString(4, avaliacaoFisica.getPernaEsquerda());
            stmt.setString(5, avaliacaoFisica.getPernaDireito());
            stmt.setString(6, avaliacaoFisica.getCintura());
            stmt.setString(7, avaliacaoFisica.getAbdomen());
            stmt.setString(8, avaliacaoFisica.getBusto());
            stmt.setString(9, avaliacaoFisica.getPescoco());
            stmt.setString(10, avaliacaoFisica.getGorduraCorporal());
            stmt.setString(11, avaliacaoFisica.getBancoDeWells());
            stmt.setString(12, avaliacaoFisica.getAltura());
            stmt.setString(13, avaliacaoFisica.getPeso());
            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    avaliacaoFisica.setId(rs.getInt(1));
                }
            }

        }
    }

    public ArrayList<AvaliacaoFisica> listarAvaliacoesFisicas(Aluno aluno) throws SQLException {
        ArrayList<AvaliacaoFisica> avaliacoesFisicas = new ArrayList<>();
        String sql = "select a.id, a.bracoEsquerdo, a.bracoDireito, a.pernaEsquerda, a.pernaDireita, a.cintura, a.abdomen, a.busto, a.pescoco, a.gorduraCorporal, a.bancoDeWells, a.altura, a.peso from avaliacaoFisica a where id_aluno = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, aluno.getId());
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                avaliacoesFisicas.add(mapearAvaliacaoFisica(rs));
            }
        }
        return avaliacoesFisicas;
    }

    public static AvaliacaoFisica mapearAvaliacaoFisica(ResultSet rs) throws SQLException {
        AvaliacaoFisica avaliacaoFisica = new AvaliacaoFisica(null, null, null, null, null, null, null, null, null, null, null, null, 0);
        avaliacaoFisica.setId(rs.getInt("id"));
        avaliacaoFisica.setBracoEsquerdo(rs.getString("bracoEsquerdo"));
        avaliacaoFisica.setBracoDireito(rs.getString("bracoDireito"));
        avaliacaoFisica.setPernaEsquerda(rs.getString("pernaEsquerda"));
        avaliacaoFisica.setPernaDireito(rs.getString("pernaDireita"));
        avaliacaoFisica.setCintura(rs.getString("cintura"));
        avaliacaoFisica.setAbdomen(rs.getString("abdomen"));
        avaliacaoFisica.setBusto(rs.getString("busto"));
        avaliacaoFisica.setPescoco(rs.getString("pescoco"));
        avaliacaoFisica.setGorduraCorporal(rs.getString("gorduraCorporal"));
        avaliacaoFisica.setBancoDeWells(rs.getString("bancoDeWells"));
        avaliacaoFisica.setAltura(rs.getString("altura"));
        avaliacaoFisica.setPeso(rs.getString("peso"));
        return avaliacaoFisica;
    }
}
