package pullBases;

public class ConcreteObserver implements Observer {
    private final String name;

    public ConcreteObserver(String name) {
        this.name = name;
    }

    @Override
    public void update(ConcreteSubject subject) {
        // Accede al estado del sujeto (enfoque PULL)
        Integer state = subject.getSbjectState();
        System.out.println(name + ": El estado del sujeto ha cambiado a: " + state);
    }
}