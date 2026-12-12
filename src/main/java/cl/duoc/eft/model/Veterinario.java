package cl.duoc.eft.model;

/**
 * Clase base para los veterinarios de la clínica, con datos comunes
 * y validaciones básicas al asignar valores.
 */
public abstract class Veterinario implements Calculable {

    private int id;
    private String rut;
    private String nombre;
    private double tarifaBase;

    /**
     * Inicializa los datos principales usando los setters para aplicar validaciones.
     *
     * @param rut RUT del veterinario
     * @param nombre nombre completo del veterinario
     * @param tarifaBase tarifa base asociada
     */
    protected Veterinario(String rut, String nombre, double tarifaBase) {
        setRut(rut);
        setNombre(nombre);
        setTarifaBase(tarifaBase);
    }

    public int getId() {
        return id;
    }

    /**
     * Asigna el identificador del registro evitando valores negativos.
     *
     * @param id identificador del veterinario
     */
    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("El id no puede ser negativo.");
        }
        this.id = id;
    }

    public String getRut() {
        return rut;
    }

    /**
     * Asigna y limpia el RUT verificando que no venga vacío.
     *
     * @param rut RUT sin espacios extremos
     */
    public void setRut(String rut) {
        if (rut == null || rut.isBlank()) {
            throw new IllegalArgumentException("Falta ingresar el RUT.");
        }
        this.rut = rut.trim();
    }

    public String getNombre() {
        return nombre;
    }

    /**
     * Asigna y limpia el nombre verificando que no venga vacío.
     *
     * @param nombre nombre sin espacios extremos
     */
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Falta ingresar el nombre.");
        }
        this.nombre = nombre.trim();
    }

    public double getTarifaBase() {
        return tarifaBase;
    }

    /**
     * Asigna la tarifa base exigiendo que no sea negativa.
     *
     * @param tarifaBase monto base en pesos
     */
    public void setTarifaBase(double tarifaBase) {
        if (tarifaBase < 0) {
            throw new IllegalArgumentException("La tarifa base no puede ser negativa.");
        }
        this.tarifaBase = tarifaBase;
    }

    /**
     * Indica el tipo de contrato de la subclase correspondiente.
     *
     * @return etiqueta del tipo de contrato
     */
    public abstract String getTipoContrato();

    /**
     * Entrega un texto corto con nombre, RUT y tipo de contrato.
     *
     * @return resumen legible del veterinario
     */
    @Override
    public String resumen() {
        return nombre + " (" + rut + ") - " + getTipoContrato();
    }
}