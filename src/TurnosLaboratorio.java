import java.util.LinkedList;

public class TurnosLaboratorio {

    private LinkedList<String> cola = new LinkedList<>();

    public void ingresarTurno(String turno){
        if (turno.equalsIgnoreCase("turno preferencial")){
            cola.addFirst(turno);
        } else {
            cola.addLast(turno);
        }
    }

    public void mostrarCola(){
        System.out.println(cola);
    }

    public static void main(String[] args){
        TurnosLaboratorio lab = new TurnosLaboratorio();

        lab.ingresarTurno("turno preferencial");
        lab.ingresarTurno("Turno 32");
        lab.ingresarTurno("turno preferencial");
        lab.ingresarTurno("turno 33");

        lab.mostrarCola();
    }
}
