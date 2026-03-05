package clinica.Pila;
public class NodoDiagnostico {

    public Diagnostico dato;
    public NodoDiagnostico siguiente;

    public NodoDiagnostico(Diagnostico dato) {
        this.dato = dato;
    }
}