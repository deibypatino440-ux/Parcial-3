package clinica.Cola;
/**
 * Implementación de una cola FIFO usando lista enlazada.
 */
public class ColaPacientes {

    private NodoPaciente frente;
    private NodoPaciente ultimo;
    private int tamanio;

    /**
     * Inserta un paciente al final de la cola.
     * Complejidad: O(1)
     */
    public void enqueue(Paciente p) {

        NodoPaciente nuevo = new NodoPaciente(p);

        if (isEmpty()) {
            frente = nuevo;
            ultimo = nuevo;
        } else {
            ultimo.siguiente = nuevo;
            ultimo = nuevo;
        }

        tamanio++;
    }

    /**
     * Atiende al primer paciente.
     * Complejidad: O(1)
     */
    public Paciente dequeue() {

        if (isEmpty()) {
            System.out.println("La cola está vacía");
            return null;
        }

        Paciente p = frente.dato;
        frente = frente.siguiente;
        tamanio--;

        if (frente == null) {
            ultimo = null;
        }

        return p;
    }

    public Paciente peek() {
        if (isEmpty()) return null;
        return frente.dato;
    }

    public boolean isEmpty() {
        return frente == null;
    }

    public int tamanio() {
        return tamanio;
    }

    public void mostrarCola() {

        NodoPaciente aux = frente;

        while (aux != null) {
            System.out.println(aux.dato);
            aux = aux.siguiente;
        }
    }
}