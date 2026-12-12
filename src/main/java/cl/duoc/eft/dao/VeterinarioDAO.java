package cl.duoc.eft.dao;

import cl.duoc.eft.model.Veterinario;
import java.util.List;

public interface VeterinarioDAO {
    List<Veterinario> obtenerTodos() throws PersistenciaException;
    void insertar(Veterinario v) throws PersistenciaException;
    void actualizar(Veterinario v) throws PersistenciaException;
    void eliminar(int id) throws PersistenciaException;
}
