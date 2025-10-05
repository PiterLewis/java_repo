package patronState;

public class Rojo implements TrafficLightState{

	@Override
	public void show() {
		System.out.println("Rojoo");
		
	}
	
	public TrafficLightState nextState() {
		return new Verde();
	}

}
