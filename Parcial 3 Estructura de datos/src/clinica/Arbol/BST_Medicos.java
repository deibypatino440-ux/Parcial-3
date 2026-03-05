package clinica.Arbol;

 
public class BST_Medicos {

    private NodoMedico raiz;

    // Método público que llama al recursivo
    public Medico buscar(int codigo) {
        return buscarRec(raiz, codigo);
    }

    // MÉTODO QUE PREGUNTASTE
    private Medico buscarRec(NodoMedico n, int codigo) {

        if (n == null)
            return null;

        if (codigo == n.dato.codigo)
            return n.dato;

        if (codigo < n.dato.codigo)
            return buscarRec(n.izq, codigo);
        else
            return buscarRec(n.der, codigo);
    }
}