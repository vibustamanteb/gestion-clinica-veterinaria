package cl.duoc.eft.model;

/**
 * Clase base que representa a un veterinario de la clínica.
 */
public abstract class Veterinario {

    private int id;
    private String rut;
    private String nombre;
    private String tipoContrato;

    public Veterinario() {
    }

    public Veterinario(int id, String rut, String nombre, String tipoContrato) {
        this.id = id;
        this.rut = rut;
        this.nombre = nombre;
        this.tipoContrato = tipoContrato;
    }

    /**
     * Calcula el costo o remuneración total según el tipo de contrato.
     *
     * @return monto calculado del veterinario
     */
    public abstract double calcularCosto();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipoContrato() {
        return tipoContrato;
    }

    public void setTipoContrato(String tipoContrato) {
        this.tipoContrato = tipoContrato;
    }
}