package clinica.Cola;

/**
 * Representa un paciente en urgencias.
 */
public class Paciente {

    public String documento;
    public String nombre;
    public String fechaIngreso;
    public int triage;
    public String motivo;

    public Paciente(String documento, String nombre, String fechaIngreso, int triage, String motivo) {
        this.documento = documento;
        this.nombre = nombre;
        this.fechaIngreso = fechaIngreso;
        this.triage = triage;
        this.motivo = motivo;
    }

    public Paciente() {
    }

    @Override
    public String toString() {
        return nombre + " | Doc: " + documento + " | Triage: " + triage + " | Motivo: " + motivo;
    }
}