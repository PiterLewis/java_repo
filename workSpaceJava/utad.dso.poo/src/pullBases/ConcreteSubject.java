package pullBases;

import java.util.ArrayList;
import java.util.List;

public class ConcreteSubject implements Subject {
    private final List<Observer> observers = new ArrayList<>();
    private Integer subjectState = 1; // Estado interno del sujeto

    @Override
    public void attach(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void dettach(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(this); // Notifica a cada observador
        }
    }

    // Método para cambiar el estado y notificar a los observadores
    public void setState(Integer newState) {
        this.subjectState = newState;
        notifyObservers(); // Notifica a los observadores después del cambio
    }

    // Método para que los observadores obtengan el estado (enfoque PULL)
    public Integer getSbjectState() {
        return subjectState;
    }
}