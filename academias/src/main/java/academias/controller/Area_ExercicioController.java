package academias.controller;

import java.sql.SQLException;

import academias.model.Area;
import academias.model.Dao.Area_ExercicioDAO;
import academias.model.Exercicio;

public class Area_ExercicioController {
    private Area_ExercicioDAO DAOa_e;

    public Area_ExercicioController() {
        DAOa_e = new Area_ExercicioDAO();
    }

    public void removerExercicio_Area(int id_exercicio, int id_area) {
        try {
            DAOa_e.removerExercicio_Area(id_exercicio, id_area);
        } catch (SQLException e) {
            System.err.println("Erro ao remover exercicio de area: " + e.getMessage());
        }
    }

    public void inserirExercicio_Area(Exercicio ex, Area a) {
        try {
            DAOa_e.inserirExercicio_Area(ex, a);
        } catch(SQLException e) {
            System.err.println("Erro ao inserir exercicio em area: " + e.getMessage());
        }
    }
}
