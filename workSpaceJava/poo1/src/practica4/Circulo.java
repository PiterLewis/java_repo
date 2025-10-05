package practica4;
import java.util.Scanner;

//hacemos una clase de tipo Circulo
public class Circulo {
   
	//creamos una constante para definir pi
	//creamos una clase privada Double que haga de radio
    public static final Double numeroPi = 3.1416;
    private Double radio;
    
    //creamos el contructor principal, para cuando llamemos
    //a la clase,le podamos pasar un entero que haga de radio
    public Circulo(Double radio) {
        this.radio = radio;
    }

    // implementamos una clase Double que se llama area
    // que devuelva el area a través de la operacion matematica de pi x r2
    public Double area() {
        return numeroPi * radio * radio;
    }

    // hacemos lo mismo con una clase de tipo longitud
    public Double longitud() {
        return 2 * numeroPi * radio;
    }

    //main
    public static void main(String[] args) {
        
    	//abrimos el escaner que nos permite capturar por terminal
        Scanner scanner = new Scanner(System.in);
        
        //printeamos y escaneamos el valor que queramos para el radio
        System.out.print("Introduce el radio del círculo: ");
        Double radio = scanner.nextDouble();

        //le pasamos dicho valor a un tipo de objeto circulo que creamos con new
        Circulo circulo = new Circulo(radio);

        // definimos un valor de tipo area y longitud accediendo a los valores que devuelven
        // las funciones
        
        Double area = circulo.area();
        Double longitud = circulo.longitud();

        // imprimimos dichos valores de las clases
        System.out.println("El área del círculo es: " + area);
        System.out.println("La longitud de la circunferencia es: " + longitud);

       
        scanner.close();
    }
}