package practica6;

public class RealTimeProgram extends Process {
    public static final Integer DEF_PRIORITY_REAL_TIME = 4;

    public RealTimeProgram(String nombre) {
        super(DEF_PRIORITY_REAL_TIME, nombre);
    }

    @Override
    public String toString() {
        return "RealTimeProgram [" + super.toString() + "]";
    }
}
