package cl.duoc.eft.model;

public class VeterinarioPlanta extends Veterinario {

    public static final String TIPO = "Planta";
    private boolean bonoUrgencia;

    public VeterinarioPlanta(String rut, String nombre, double tarifaBase, boolean bonoUrgencia) {
        super(rut, nombre, tarifaBase);
        this.bonoUrgencia = bonoUrgencia;
    }

    public boolean isBonoUrgencia() {
        return bonoUrgencia;
    }

    public void setBonoUrgencia(boolean bonoUrgencia) {
        this.bonoUrgencia = bonoUrgencia;
    }

    @Override
    public String getTipoContrato() {
        return TIPO;
    }

    @Override
    public double calcularCosto() {
        if (bonoUrgencia) {
            return getTarifaBase() * 1.15;
        }
        return getTarifaBase();
    }

    @Override
    public String resumen() {
        String estadoBono = bonoUrgencia ? "bono urgencia si" : "bono urgencia no";
        return super.resumen() + " - " + estadoBono;
    }
}
