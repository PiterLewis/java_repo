package utad.dso.poo.tema1;

public class Main {
	public static void main(String []args) {
		Engine miMotor= new Engine("Eléctrico");
		miMotor.encender();
		
		ElectricCar miTesla = new ElectricCar(miMotor);
		miTesla.avanzar();
		
		System.out.println();
	}
}
