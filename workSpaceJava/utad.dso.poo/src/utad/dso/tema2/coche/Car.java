package utad.dso.tema2.coche;


public class Car {

	private String marca;
	private String modelo;
	private String color;
	private Engine motor;
	
	public Car(String marca, String modelo, String color, Engine motor) {
		super(); //buena practica por si en un futuro hereda de algo
		this.marca= marca;
		this.modelo= modelo;
		this.color= color;
		
		//Inyección Relación Débil
		this.motor= motor;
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
	
	//g y s de motor
	public Engine getMotor() {
		return motor;
	}
	public void setMotor(Engine motor) {
		this.motor = motor;
	}
	
	public void avanzar() {
		System.out.println("El coche esta avanzando");
	}
	
	public void parar() {
		System.out.println("El coche se paro");
	}
	
	public void encender() {
		System.out.println("El coche se encendio");
	}
	
	public static void main(String[] args) {
		Engine electricEngine = new Engine("electrico");
		Car electricCar = new Car("Tesla", "model3", "rojo", electricEngine);
		Car electricCarr = new HerencyElectricCar("Tesla", "Model3", "rojo");
	}
	
}	
