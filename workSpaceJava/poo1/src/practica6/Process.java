package practica6;

public class Process implements Comparable<Process> {
    private static Integer numeroDeProcesosCreados;
    protected Integer pid;
    protected Integer priority;
    protected String nombre;

    static {
        numeroDeProcesosCreados = 0;
    }

    public Process(String nombre) {
        this(0, nombre);
    }

    public Process(Integer priority, String nombre) {
        this.priority = priority;
        this.nombre = nombre;
        this.pid = ++numeroDeProcesosCreados;
    }

    public int compareTo(Process otroProceso) {
        return this.priority.compareTo(otroProceso.priority);
    }

    @Override
    public String toString() {
        return "Process [pid="+ pid + ", priority=" + priority + ", nombre=" + nombre + "]";
    }
}
