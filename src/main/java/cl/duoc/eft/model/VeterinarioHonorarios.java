package cl.duoc.eft.model;

public class VeterinarioHonorarios extends Veterinario {

    public static final String TIPO = "Honorarios";
    private int horasOperativo;

    public VeterinarioHonorarios(String rut, String nombre, double tarifaBase, int horasOperativo) {
        super(rut, nombre, tarifaBase);
        setHorasOperativo(horasOperativo);
    }

    public int getHorasOperativo() {
        return horasOperativo;
    }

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

    @Override
    public double calcularCosto() {
        return getTarifaBase() * horasOperativo;
    }

    @Override
    public String resumen() {
        return super.resumen() + " - " + horasOperativo + " hrs";
    }
}
