package pullBases;

public class PullObserverPatternTest {
    public static void main(String[] args) {
        // Crear el sujeto
        ConcreteSubject concreteSubject = new ConcreteSubject();

        // Crear observadores
        ConcreteObserver observer1 = new ConcreteObserver("Observador 1");
        OctIntegerObserver observer2 = new OctIntegerObserver("Observador Octal");

        // Registrar observadores en el sujeto
        concreteSubject.attach(observer1);
        concreteSubject.attach(observer2);

        // Cambiar el estado del sujeto (notificará a los observadores)
        concreteSubject.setState(10);
        concreteSubject.setState(20);

        // Eliminar un observador
        concreteSubject.dettach(observer1);

        // Cambiar el estado nuevamente (solo notificará al observador octal)
        concreteSubject.setState(30);
    }
}