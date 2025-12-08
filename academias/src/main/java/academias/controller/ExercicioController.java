package academias.controller;

import java.sql.SQLException;
import java.util.ArrayList;

import academias.model.Area;
import academias.model.Dao.ExercicioDAO;
import academias.model.Exercicio;

public class ExercicioController {
    private ExercicioDAO DAOExercicio;

    public ExercicioController() {
        DAOExercicio = new ExercicioDAO();
    }

    public void removerExercicio(int id) {
        try {
            DAOExercicio.removerExercicio(id);
        } catch (SQLException e) {
            System.err.println("Erro ao remover Exercicio: " + e.getMessage());
        }
    }

    public void inserirExercicio(Exercicio exercicio) {
        try {
            DAOExercicio.inserirExercicio(exercicio);
        } catch (SQLException e) {
            System.err.println("Erro ao inserir exercicio no banco: " + e.getMessage());
        }
    }

    public ArrayList<Exercicio> listarExercicios(Area area) {
        try {
            return DAOExercicio.listarExercicios(area);
        } catch (SQLException e) {
            System.err.println("erro ao listar exercicios por area: " + e.getMessage());
            return null;
        }
    }

    public Exercicio buscarExercicio(int id) {
        try {
            return DAOExercicio.buscarExercicio(id);
        } catch (SQLException e) {
            System.err.println("Erro ao buscar Exercicio: " + e.getMessage());
            return null;
        }
    }

    public ArrayList<Exercicio> listarExercicios() {
        try {
            return DAOExercicio.listarExercicios();
        } catch (SQLException e) {
            System.err.println("erro ao listar exercicios: " + e.getMessage());
            return null;
        }
    }
}
