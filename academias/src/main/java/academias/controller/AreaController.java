package academias.controller;

import java.sql.SQLException;
import java.util.ArrayList;

import academias.model.Academia;
import academias.model.Area;
import academias.model.Dao.AreaDAO;

public class AreaController {
    private AreaDAO DAOArea;

    public AreaController() {
        DAOArea = new AreaDAO();
    }

    public void removerArea(int id) {
        try {
            DAOArea.removerArea(id);
        } catch (SQLException e) {
            System.err.println("Erro ao remover area: " + e.getMessage());
        }
    }

    public void inserirArea(Area area) {
        try {
            DAOArea.inserirArea(area);
        } catch (SQLException e) {
            System.err.println("Erro ao inserir area no banco: " + e.getMessage());
        }
    }

    public ArrayList<Area> listarAreas(Academia academia) {
        try {
            return DAOArea.listarAreas(academia);
        } catch (SQLException e) {
            System.err.println("Erro ao listar areas por academia: " + e.getMessage());
            return null;
        }
    }

    public Area buscarArea(int id) {
        try {
            return DAOArea.buscarArea(id);
        } catch (SQLException e) {
            System.err.println("Erro ao buscar Area: " + e.getMessage());
            return null;
        }
    }

    public ArrayList<Area> listarAreas() {
        try {
            return DAOArea.listarAreas();
        } catch (SQLException e) {
            System.err.println("Erro ao listar areas: " + e.getMessage());
            return null;
        }
    }
}
