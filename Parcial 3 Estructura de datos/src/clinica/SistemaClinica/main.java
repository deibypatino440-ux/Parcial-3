package clinica.SistemaClinica;

import clinica.Cola.ColaPacientes;
import clinica.Cola.Paciente;

public class main { // Todo DEBE estar dentro de esta clase

    public static void main(String[] args) {

        ColaPacientes cola = new ColaPacientes();

        cola.enqueue(new Paciente("1","Juan Perez","10/05",3,"Dolor cabeza"));
        cola.enqueue(new Paciente("2","Ana Gomez","10/05",2,"Fiebre"));
        cola.enqueue(new Paciente("3","Luis Diaz","10/05",4,"Fractura"));
        cola.enqueue(new Paciente("4","Maria Lopez","10/05",1,"Infarto"));
        cola.enqueue(new Paciente("5","Pedro Ruiz","10/05",5,"Dolor leve"));
        cola.enqueue(new Paciente("6","Carlos Vega","10/05",2,"Fiebre"));

        System.out.println("Atendiendo pacientes:");

        for(int i=0; i<3; i++){
            Paciente p = cola.dequeue();
            if(p != null) {
                System.out.println("Atendido: " + p.nombre);
            }
        }

        System.out.println("\nEstado de la cola:");
        cola.mostrarCola();
    }
}