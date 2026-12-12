package cl.duoc.eft.model;

/**
 * Veterinario a honorarios que cobra según horas trabajadas y tarifa.
 */
public class VeterinarioHonorarios extends Veterinario {

    private int horasTrabajadas;
    private double valorHora;

    public VeterinarioHonorarios() {
        super();
    }

    public VeterinarioHonorarios(int id, String rut, String nombre, int horasTrabajadas, double valorHora) {
        super(id, rut, nombre, "Honorarios");
        this.horasTrabajadas = horasTrabajadas;
        this.valorHora = valorHora;
    }

    /**
     * Calcula el monto multiplicando las horas por el valor hora.
     *
     * @return total a pagar por honorarios
     */
    @Override
    public double calcularCosto() {
        return horasTrabajadas * valorHora;
    }

    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }

    public void setHorasTrabajadas(int horasTrabajadas) {
        this.horasTrabajadas = horasTrabajadas;
    }

    public double getValorHora() {
        return valorHora;
    }

    public void setValorHora(double valorHora) {
        this.valorHora = valorHora;
    }
}