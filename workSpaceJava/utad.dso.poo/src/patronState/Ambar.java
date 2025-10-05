package patronState;

public class Ambar implements TrafficLightState {

	@Override
	public void show() {
		System.out.println("Amarillooo");
		
	}
	
	
    public TrafficLightState nextState() {
	    return new Rojo(); // Después del amarillo viene el rojo
		}
}	
