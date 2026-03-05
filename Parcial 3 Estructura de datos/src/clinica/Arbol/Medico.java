package clinica.Arbol;

public class Medico {

    int codigo;
    String nombre;
    String especialidad;
    String turno;
    int pacientesAtendidos;

    public Medico(int codigo, String nombre, String especialidad, String turno, int pacientesAtendidos) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.turno = turno;
        this.pacientesAtendidos = pacientesAtendidos;
    }

    @Override
    public String toString() {
        return codigo + " | " + nombre + " | " + especialidad + " | " + turno;
    }
}