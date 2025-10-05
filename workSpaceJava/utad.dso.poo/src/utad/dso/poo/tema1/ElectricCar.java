package utad.dso.poo.tema1;

public class ElectricCar {
	
	private Engine motor;
	
	public ElectricCar(Engine motor) {
		this.motor = motor;
		// this.motor = new Motor();
		
	}
	public void avanzar() {
		this.motor.encender();
		System.out.println("Avanzando");
	}
	
	public Engine getMotor() {
		return motor;
	}
	public void setMotor(Engine motor) {
		this.motor = motor;
	}
	@Override
	public String toString() {
		return "ElectricCar [motor=" + motor + "]";
	}
	
}
