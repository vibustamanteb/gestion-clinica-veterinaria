package cl.duoc.eft.model;

/**
 * Veterinario contratado en planta con sueldo base y bono opcional.
 */
public class VeterinarioPlanta extends Veterinario {

    private double sueldoBase;
    private boolean tieneBono;

    public VeterinarioPlanta() {
        super();
    }

    public VeterinarioPlanta(int id, String rut, String nombre, double sueldoBase, boolean tieneBono) {
        super(id, rut, nombre, "Planta");
        this.sueldoBase = sueldoBase;
        this.tieneBono = tieneBono;
    }

    /**
     * Calcula el total sumando el bono cuando corresponde.
     *
     * @return total a pagar para veterinario de planta
     */
    @Override
    public double calcularCosto() {
        if (tieneBono) {
            return sueldoBase * 1.15;
        }
        return sueldoBase;
    }

    public double getSueldoBase() {
        return sueldoBase;
    }

    public void setSueldoBase(double sueldoBase) {
        this.sueldoBase = sueldoBase;
    }

    public boolean isTieneBono() {
        return tieneBono;
    }

    public void setTieneBono(boolean tieneBono) {
        this.tieneBono = tieneBono;
    }
}