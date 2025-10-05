package practica6;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class Scheduler {
    private List<Process> miLista; 
    private Integer maxProcesses;

    public Scheduler(Integer maxProcesses) {
        this.miLista = new ArrayList<>();
        this.maxProcesses = maxProcesses;
    }

    // Añade un proceso y ordena por prioridad
    public void add(Process process) {
        if (miLista.size() < maxProcesses) {
            miLista.add(process);
            Collections.sort(miLista);
        } else {
            System.out.println("Límite de procesos alcanzado.");
        }
    }

    // Obtiene el próximo proceso o devuelve un proceso nulo si no hay más
    public Process next() {
        // Nota: Pedí ayuda para simplificar este método usando el operador ternario
        return miLista.size() > 0 ? miLista.remove(0) : new Process(0, "Proceso Nulo");
    }

    public static void main(String[] args) {
        Process programa1 = new Process(2, "programaNormal");
        Process programa2 = new RealTimeProgram("tiempoReal");
        Process programa3 = new BackGroundProgram("segundoPlano");
        
        Scheduler planificador = new Scheduler(3);
        planificador.add(programa1);
        planificador.add(programa2);
        planificador.add(programa3);
        System.out.println(planificador.next());
        System.out.println(planificador.next());
        planificador.add(programa3);
        System.out.println(planificador.next());
        planificador.add(programa2);
        System.out.println(planificador.next());
        System.out.println(planificador.next());
        System.out.println(planificador.next());
    }
}
