package utad.dso.tema2.coche;



public class HerencyElectricCar extends Car {
	
	public HerencyElectricCar(String marca, String modelo, String color) {
		super(marca,modelo, color, new Engine("electrico"));
	}
	public static void main(String[] args) {
		
	}
}
