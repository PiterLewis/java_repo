package practica6;

public class BackGroundProgram extends Process {
    public static final Integer DEF_PRIORITY_BACK_GROUND = 1;

    public BackGroundProgram(String nombre) {
        super(DEF_PRIORITY_BACK_GROUND, nombre);
    }

    @Override
    public String toString() {
        return "BackGroundProgram [" + super.toString() + "]";
    }
}
