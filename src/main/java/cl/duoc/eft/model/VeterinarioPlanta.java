package cl.duoc.eft.model;

/**
 * Veterinario de planta con tarifa base y opción de bono de urgencia.
 */
public class VeterinarioPlanta extends Veterinario {

    public static final String TIPO = "Planta";
    private boolean bonoUrgencia;

    /**
     * Crea un veterinario de planta con sus datos base y estado de bono.
     *
     * @param rut RUT del veterinario
     * @param nombre nombre completo del veterinario
     * @param tarifaBase tarifa base asignada
     * @param bonoUrgencia indica si aplica bono de urgencia
     */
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

    /**
     * Calcula el costo aplicando un 15% adicional si tiene bono de urgencia.
     *
     * @return monto total calculado
     */
    @Override
    public double calcularCosto() {
        if (bonoUrgencia) {
            return getTarifaBase() * 1.15;
        }
        return getTarifaBase();
    }

    /**
     * Agrega el estado del bono de urgencia al resumen del veterinario.
     *
     * @return texto con datos generales y estado del bono
     */
    @Override
    public String resumen() {
        String estadoBono = bonoUrgencia ? "bono urgencia si" : "bono urgencia no";
        return super.resumen() + " - " + estadoBono;
    }
}