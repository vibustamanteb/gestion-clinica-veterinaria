package cl.duoc.eft.model;

/**
 * Veterinario a honorarios que cobra según las horas trabajadas en operativo.
 */
public class VeterinarioHonorarios extends Veterinario {

    public static final String TIPO = "Honorarios";
    private int horasOperativo;

    /**
     * Crea un veterinario a honorarios validando las horas de operativo.
     *
     * @param rut RUT del veterinario
     * @param nombre nombre completo del veterinario
     * @param tarifaBase valor por hora base
     * @param horasOperativo cantidad de horas trabajadas
     */
    public VeterinarioHonorarios(String rut, String nombre, double tarifaBase, int horasOperativo) {
        super(rut, nombre, tarifaBase);
        setHorasOperativo(horasOperativo);
    }

    public int getHorasOperativo() {
        return horasOperativo;
    }

    /**
     * Asigna las horas de operativo exigiendo que sean mayores que cero.
     *
     * @param horasOperativo cantidad de horas trabajadas
     */
    public void setHorasOperativo(int horasOperativo) {
        if (horasOperativo <= 0) {
            throw new IllegalArgumentException("Las horas deben ser mayor que 0.");
        }
        this.horasOperativo = horasOperativo;
    }

    @Override
    public String getTipoContrato() {
        return TIPO;
    }

    /**
     * Calcula el costo multiplicando la tarifa base por las horas de operativo.
     *
     * @return monto total calculado
     */
    @Override
    public double calcularCosto() {
        return getTarifaBase() * horasOperativo;
    }

    /**
     * Agrega las horas de operativo al resumen base del veterinario.
     *
     * @return texto con datos generales y horas trabajadas
     */
    @Override
    public String resumen() {
        return super.resumen() + " - " + horasOperativo + " hrs";
    }
}