package cl.duoc.eft.repository;

import cl.duoc.eft.dao.PersistenciaException;
import cl.duoc.eft.dao.VeterinarioDAO;
import cl.duoc.eft.model.Veterinario;

import java.util.ArrayList;
import java.util.List;

public class VeterinarioRepository {

    private final VeterinarioDAO dao;

    public VeterinarioRepository(VeterinarioDAO dao) {
        if (dao == null) {
            throw new IllegalArgumentException("DAO nulo.");
        }
        this.dao = dao;
    }

    public List<Veterinario> listar() throws PersistenciaException {
        return dao.obtenerTodos();
    }

    public List<Veterinario> buscar(List<Veterinario> base, String q) {
        if (q == null || q.isBlank()) {
            return new ArrayList<>(base);
        }
        String f = q.trim().toLowerCase();
        List<Veterinario> res = new ArrayList<>();
        for (Veterinario v : base) {
            if (v.getRut().toLowerCase().contains(f)
                    || v.getNombre().toLowerCase().contains(f)
                    || v.getTipoContrato().toLowerCase().contains(f)) {
                res.add(v);
            }
        }
        return res;
    }

    public void guardar(Veterinario v) throws PersistenciaException {
        if (v.getId() == 0) {
            dao.insertar(v);
        } else {
            dao.actualizar(v);
        }
    }

    public void borrar(int id) throws PersistenciaException {
        dao.eliminar(id);
    }

    public double total(Veterinario v) {
        return v.calcularCosto();
    }

    public double total(List<Veterinario> lista) {
        double acc = 0;
        for (Veterinario v : lista) {
            acc += v.calcularCosto();
        }
        return acc;
    }
}
