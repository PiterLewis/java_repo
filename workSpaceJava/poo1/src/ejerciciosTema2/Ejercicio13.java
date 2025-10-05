package ejerciciosTema2;

public class Ejercicio13 {
	
	public static final Integer DEFAULT_VALUE = 0;
	//crear la clase CARACT - CLASE - NOMBRE
	private Integer x;
	private Integer y;
	private Boolean desplazado;
	
	public Ejercicio13() {
		this(Ejercicio13.DEFAULT_VALUE, Ejercicio13.DEFAULT_VALUE);
	}
	public Ejercicio13(Integer x) {
		this(x, Ejercicio13.DEFAULT_VALUE);
	}
	//Declaracion de constructores
	public Ejercicio13(Integer x, Integer y) {
		this.x = x;
		this.y = y;
		this.desplazado = true;
	}
	
	
	public Integer getX() {
		
		return this.x;
	
	}
	
	public void setX(Integer X) {
		
		this.x= x;
	}
	
	public Integer getY() {
		return y;
	}
	public void setY(Integer y) {
		this.y = y;
	}
	
	
	public String toString() {
		return "Ejercicio13 [x=" + x + ", y=" + y + "]";
	}
	
	/*public String toString() {
		return "[Ejercicio13 x =" +this.x+"y="+this.y" ]";
	}*/
	
	public void moverseHastaElPunto(Ejercicio13 ejercicio13) {
		this.x = ejercicio13.x;
		this.y = ejercicio13.y;
	}
	public static void main(String[] args) {
		
		Ejercicio13 ejercicio13 = new Ejercicio13();
		Ejercicio13 ejercicio14 = new Ejercicio13(2);
		Ejercicio13 ejercicio15 = new Ejercicio13(3,4);
		
		
		System.out.println(ejercicio13);
		System.out.println(ejercicio14);
		System.out.println(ejercicio15);
		ejercicio13.moverseHastaElPunto(ejercicio15);
		System.out.println("Desplazo"+ ejercicio13);
	}
	
	

	
}
