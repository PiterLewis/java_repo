package utad.dso.poo.tema1;

public class Car {
	private String marca;
	private String modelo;
	private String color;
	
	public Car(String marca, String modelo, String color) {
		super();
		this.marca = marca;
		this.modelo = modelo;
		this.color = color;
	}
	
	public void avanzar(){
		System.out.println("avanzando...");
	}
	public void parar(){
		System.out.println("Parado");
	}	
	public String getMarca() {
		return marca;
	}
	public String getModelo() {
		return modelo;
	}
	public String getColor() {
		return color;
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}
	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
	public void setColor(String color) {
		this.color = color;
	}
	
	
	
	public static void main(String[] args) {
		Car myCar = new Car("Peugeot","208","rojo");
		Car yourCar = new Car("Land Rover","Discovery","gris");
		
		System.out.println(myCar.getColor());
		myCar.setColor("verde");
		System.out.println(myCar.getColor());
		
		
		myCar.avanzar();
	}
}