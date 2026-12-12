package cl.duoc.eft.dao;

import cl.duoc.eft.model.Veterinario;
import java.util.List;

/**
 * Define las operaciones de acceso a datos para los veterinarios de la clínica.
 */
public interface VeterinarioDAO {

    /**
     * Obtiene todos los veterinarios registrados en la base de datos.
     *
     * @return lista con los veterinarios encontrados
     * @throws PersistenciaException si falla la consulta o la conexión
     */
    List<Veterinario> obtenerTodos() throws PersistenciaException;

    /**
     * Registra un nuevo veterinario en la base de datos.
     *
     * @param v veterinario a insertar
     * @throws PersistenciaException si ocurre un error al guardar el registro
     */
    void insertar(Veterinario v) throws PersistenciaException;

    /**
     * Actualiza los datos de un veterinario existente.
     *
     * @param v veterinario con los datos modificados
     * @throws PersistenciaException si ocurre un error al actualizar el registro
     */
    void actualizar(Veterinario v) throws PersistenciaException;

    /**
     * Elimina un veterinario según su identificador.
     *
     * @param id identificador del veterinario a eliminar
     * @throws PersistenciaException si ocurre un error al borrar el registro
     */
    void eliminar(int id) throws PersistenciaException;
}
