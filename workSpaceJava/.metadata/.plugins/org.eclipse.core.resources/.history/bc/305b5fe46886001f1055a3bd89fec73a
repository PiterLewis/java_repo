package practica2;

public class Ejercicio2 {
    public static void main(String[] args) {
        // Declarar las dos variables String
        String cadena1 = "Hola";
        String cadena2 = "lector";

      
        boolean sonIguales = true;
        if (cadena1.length() == cadena2.length()) {
            for (int i = 0; i < cadena1.length(); i++) {
                if (cadena1.charAt(i) != cadena2.charAt(i)) {
                    sonIguales = false;
                    break;
                }
            }
        } else {
            sonIguales = false;
        }

        
        if (sonIguales) {
            System.out.println("Las cadenas son iguales.");
        } else {
            System.out.println("Las cadenas son diferentes.");
        }

        
        System.out.println("Longitud de '" + cadena1 + "': " + cadena1.length());
        System.out.println("Longitud de '" + cadena2 + "': " + cadena2.length());

      
        if (cadena1.length() > 1) {
            System.out.println("Segundo carácter de '" + cadena1 + "': " + cadena1.charAt(1));
        } else {
            System.out.println("'" + cadena1 + "' no tiene segundo carácter.");
        }

        if (cadena2.length() > 1) {
            System.out.println("Segundo carácter de '" + cadena2 + "': " + cadena2.charAt(1));
        } else {
            System.out.println("'" + cadena2 + "' no tiene segundo carácter.");
        }

       
        String concatenado = cadena1.concat(cadena2);
        System.out.println("Concatenación de las dos cadenas: " + concatenado);

       
        if (concatenado.length() >= 6) {
            System.out.println("Substring de 2 a 6 del concatenado: " + concatenado.substring(2, 6));
        } else {
            System.out.println("El concatenado no tiene suficiente longitud para extraer el substring.");
        }
    }
}
