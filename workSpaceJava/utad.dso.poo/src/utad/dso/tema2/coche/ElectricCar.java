package utad.dso.tema2.coche;

public class ElectricCar {
	
	private final String marca;
	private final String modelo;
	private final String color;
	private final Engine motor = new Engine("Electrico");
	
	public ElectricCar(String marca, String modelo, String color) {
		this.marca= marca;
		this.modelo= modelo;
		this.color= color;
	}
	
	public void encender() {
		this.motor.encender();
	}
	
	
	public void avanzar() {
		System.out.println(this + " avanzando.....🚗]");
	}
	
	@Override
	public String toString() {
		return "ElectricCar [marca=" + marca + ", modelo=" + modelo + ", color=" + color + ", motor=" + motor + "]";
	}

	public static void main(String[] args) {
		ElectricCar tesla = new ElectricCar("Tesla", "Model3", "rojo");
		tesla.encender();
		tesla.avanzar();
	}
}

