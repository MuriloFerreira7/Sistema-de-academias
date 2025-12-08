package academias.controller;

import java.sql.SQLException;
import java.util.ArrayList;

import academias.model.Academia;
import academias.model.Dao.AcademiaDAO;

public class AcademiaController {
    private AcademiaDAO DAOa;

    public AcademiaController() {
        DAOa = new AcademiaDAO();
    }

    public void removerAcademia(int id) {
        try {
            DAOa.removerAcademia(id);
        } catch (SQLException e) {
            System.err.println("Erro ao remover academia: " + e.getMessage());
        }
    }

    public void InserirAcademia(Academia academia) {
        try {
            academia.validar();
            DAOa.InserirAcademia(academia);
        } catch (SQLException e) {
            System.err.println("Erro ao inserir academia: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("Erro de validação: " + e.getMessage());
        }
    }

    public ArrayList<Academia> listarAcademias() {
        try {
            return DAOa.listarAcademias();
        } catch (SQLException e) {
            System.err.println("erro ao listar academias: " + e.getMessage());
            return null;
        }
    }
}
