package practica4;
public class Operacion {

    // un programa simple que posee dos metodos estaticos 
	// de clase Integer llamados sumar y restar
    public static Integer sumar(int a, int b) {
        return a + b;
    }
    
    // ambos reciben dos parametros
    // uno realiza suma y otro resta
    
    public static Integer restar(int a, int b) {
        return a - b;
    }


    public static void main(String[] args) {
       
        int resultado = Operacion.sumar(10, 5);
        System.out.println("La suma de 10 y 5 es: " + resultado);


        // resultado y resta se igualan a la invocacion de los metodos, que reciben los mismos parametros
        // y printean el resultado concatenado de los valores
        int resta = Operacion.restar(10, 5);
        System.out.println("La resta de 10 y 5 es: " + resta);
    }
}