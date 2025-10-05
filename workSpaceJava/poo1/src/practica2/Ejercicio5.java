package practica2;

import java.util.Scanner;

public class Ejercicio5 {
    private String palabraElegida;
    private char[] letrasAdivinadas;
    private int intentosRestantes;
    private static final String[] palabras = {"Paco", "Pilar", "Eva", "Vanessa", "Rafael", "Javier", "Samuel", "Laura"};

    
    public Ejercicio5() {
        this.palabraElegida = palabras[0].toLowerCase();  // siempre se elige la primera palabra de la lista
        this.letrasAdivinadas = new char[palabraElegida.length()];
        this.intentosRestantes = 6;  // numero de intentos

        // array de letras adivinadas con guiones bajos
        for (int i = 0; i < letrasAdivinadas.length; i++) {
            letrasAdivinadas[i] = '_';
        }
    }

    
    public void adivinarLetra(char letra) {
        letra = Character.toLowerCase(letra);  //extraaa : convertimos a minuscula por si ha decidido insertarla
        boolean acierto = false;

        for (int i = 0; i < palabraElegida.length(); i++) {
            if (palabraElegida.charAt(i) == letra) {
                letrasAdivinadas[i] = letra;
                acierto = true;
            }
        }

        if (!acierto) {
            intentosRestantes--;
        }
    }

  
    public boolean haGanado() {
        for (char letra : letrasAdivinadas) {
            if (letra == '_') {
                return false;
            }
        }
        return true;
    }

    
    public boolean haPerdido() {
        return intentosRestantes == 0;
    }

    
    public String toString() {
        return "Palabra: " + String.valueOf(letrasAdivinadas) + "  Intentos restantes: " + intentosRestantes;
    }

    
    public static void main(String[] args) {
        Ejercicio5 juego = new Ejercicio5();
        Scanner scanner = new Scanner(System.in);

        System.out.println("¡Bienvenido al juego del Ahorcado!");

        while (!juego.haGanado() && !juego.haPerdido()) {
            System.out.println(juego);
            System.out.print("Introduce una letra: ");
            char letra = scanner.next().charAt(0);

            juego.adivinarLetra(letra);
        }

        if (juego.haGanado()) {
            System.out.println("felicidades Has adivinado la palabra: " + juego.palabraElegida);
        } else {
            System.out.println("has perdido. La palabra era: " + juego.palabraElegida);
        }

        scanner.close();
    }
}
