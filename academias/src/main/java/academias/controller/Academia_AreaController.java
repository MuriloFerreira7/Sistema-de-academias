package academias.controller;

import java.sql.SQLException;

import academias.model.Academia;
import academias.model.Area;
import academias.model.Dao.Academia_AreaDAO;

public class Academia_AreaController {
    private Academia_AreaDAO DAOa_a;

    public Academia_AreaController() {
        DAOa_a = new Academia_AreaDAO();
    }

    public void removerArea_Academia(int id_area, int id_academia) {
        try {
            DAOa_a.removerArea_Academia(id_area, id_academia);
        } catch (SQLException e) {
            System.err.println("Erro ao remover area de academia: " + e.getMessage());
        }
    }

    public void inserirArea_Academia(Area area, Academia academia) {
        try {
            DAOa_a.inserirArea_Academia(area, academia);
        } catch (SQLException e) {
            System.err.println("Erro ao inserir area em academia: " + e.getMessage());
        }
    }
}
