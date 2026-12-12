package cl.duoc.eft.dao;

/**
 * Excepción para errores ocurridos durante operaciones de persistencia
 * en la base de datos.
 */
public class PersistenciaException extends Exception {

    /**
     * Crea una excepción con un mensaje descriptivo del error.
     *
     * @param msg detalle del problema ocurrido
     */
    public PersistenciaException(String msg) {
        super(msg);
    }

    /**
     * Crea una excepción con mensaje y causa original para conservar el rastreo.
     *
     * @param msg detalle del problema ocurrido
     * @param cause excepción original que provocó el fallo
     */
    public PersistenciaException(String msg, Throwable cause) {
        super(msg, cause);
    }
}