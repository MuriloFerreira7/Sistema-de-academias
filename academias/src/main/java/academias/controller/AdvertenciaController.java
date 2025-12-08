package academias.controller;

import java.sql.SQLException;
import java.util.ArrayList;

import academias.model.Advertencia;
import academias.model.Aluno;
import academias.model.Dao.AdvertenciaDAO;

public class AdvertenciaController {
    private AdvertenciaDAO DAOadv;

    public AdvertenciaController() {
        DAOadv = new AdvertenciaDAO();
    }

    public void removerAdvertencia(int id) {
        try {
            DAOadv.removerAdvertencia(id);
        } catch (SQLException e) {
            System.err.println("erro ao remover advertencia: " + e.getMessage());
        }
    }

    public void inserirAdvertencia(Advertencia advertencia, int id_aluno) {
        try {
            advertencia.validar();
            DAOadv.inserirAdvertencia(advertencia, id_aluno);
        } catch (SQLException e) {
            System.err.println("erro ao inserir advertencia no banco: " + e.getMessage());
        } catch (IllegalArgumentException i) {
            System.err.println("erro de validação: " + i.getMessage());
        }
    }

    public ArrayList<Advertencia> listarAdvertencias(Aluno aluno) {
        try {
            return DAOadv.listarAdvertencias(aluno);
        } catch (SQLException e) {
            System.err.println("Erro ao listar advertencias por aluno: " + e.getMessage());
            return null;
        }
    }
}
