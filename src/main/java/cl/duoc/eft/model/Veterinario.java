package cl.duoc.eft.model;

public abstract class Veterinario implements Calculable {

    private int id;
    private String rut;
    private String nombre;
    private double tarifaBase;

    protected Veterinario(String rut, String nombre, double tarifaBase) {
        setRut(rut);
        setNombre(nombre);
        setTarifaBase(tarifaBase);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("El id no puede ser negativo.");
        }
        this.id = id;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if (rut == null || rut.isBlank()) {
            throw new IllegalArgumentException("Falta ingresar el RUT.");
        }
        this.rut = rut.trim();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Falta ingresar el nombre.");
        }
        this.nombre = nombre.trim();
    }

    public double getTarifaBase() {
        return tarifaBase;
    }

    public void setTarifaBase(double tarifaBase) {
        if (tarifaBase < 0) {
            throw new IllegalArgumentException("La tarifa base no puede ser negativa.");
        }
        this.tarifaBase = tarifaBase;
    }

    public abstract String getTipoContrato();

    @Override
    public String resumen() {
        return nombre + " (" + rut + ") - " + getTipoContrato();
    }
}
