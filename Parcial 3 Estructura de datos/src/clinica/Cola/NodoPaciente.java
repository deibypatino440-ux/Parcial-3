package clinica.Cola;
/**
 * Nodo de la lista enlazada para la cola de pacientes.
 */
public class NodoPaciente {

    public Paciente dato;
    public NodoPaciente siguiente;

    public NodoPaciente(Paciente dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}