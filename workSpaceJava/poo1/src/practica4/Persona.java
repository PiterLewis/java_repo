package practica4;
public class Persona {
	
	// atributos de la clase Persona
    private String nombre;
    private Integer edad;

    // contructor principal con doble argumento
    // recibe la edad y el entero
    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    // getters y setters para acceder y modificar el valor de los atributos ya que son privados
    public String getNombre() {
        return nombre;
    }

 
    public int getEdad() {
        return edad;
    }

    
    // un metodo para comparar cual de las clases tiene un atributo de mayor valor
    // para determinar cual de las dos clases de Persona tiene un valor mayor
    
    public static Persona mayor(Persona p1, Persona p2) {
        // si el atributo de p1 que es la clase de persona que creamos tiene
    	// una edad mayor, devuelve esa clase
    	if (p1.getEdad() >= p2.getEdad()) {
            return p1;
        } 
    	// de no ser así devuelve la segunda clase
    	else {
            return p2;
        }
    }

    
    // toString generado por eclipse que nos concatena el nombre y la edad
    @Override
    public String toString() {
        return "Persona [nombre=" + nombre + ", edad=" + edad + "]";
    }

    // metodo main para probar el valor que devuelven los metodos
    
    public static void main(String[] args) {
        Persona persona20 = new Persona("Inés", 20);
        Persona persona25 = new Persona("Paco", 25);

    // devuelve e imprime el nombre de la clase Persona que tenga la edad mas alta
        System.out.println("Entre Inés y Paco, la mayor es " + Persona.mayor(persona20, persona25));
    }
}