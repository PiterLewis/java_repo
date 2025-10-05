package pullBases;

public class OctIntegerObserver implements Observer {
    private final String name;

    public OctIntegerObserver(String name) {
        this.name = name;
    }

    @Override
    public void update(ConcreteSubject subject) {
        // Accede al estado del sujeto (enfoque PULL)
        Integer state = subject.getSbjectState();
        // Convierte el estado a octal
        String octalState = Integer.toOctalString(state);
        System.out.println(name + ": El estado del sujeto en octal es: " + octalState);
    }
}