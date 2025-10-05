package casodeuso.patronObserver;

import java.awt.*;

public class Main {

    // Ejemplo main en Patrón Observer.
    public static void main(String[] args) {
        SujetoObservable sujeto = new SujetoObservable();
        Observadores obsA = new ObservadorA();
        Observadores obsB = new ObservadorB();


        sujeto.aniadirObservador(obsA);
        sujeto.aniadirObservador(obsB);

        // METODO PUSH, le incrustamos el mensaje directamente.

        System.out.println("Primera notif");
        sujeto.notificarObservadores(" Hello Observadores !");

        System.out.println("Seg notif");
        // METODO PUSH, le incrustamos el mensaje directamente.
        sujeto.notificarObservadores(" me pica el culin");

        // METODO PUSH, le incrustamos el mensaje directamente.
        System.out.println("3º notif sin obs A");
        sujeto.eliminarObservador(obsA);
        sujeto.notificarObservadores(" mensajin del B");

    }

}
