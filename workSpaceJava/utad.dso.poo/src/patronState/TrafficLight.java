package patronState;

public class TrafficLight {
	private TrafficLightState trafficLightState;
	
	//para que por defecto se ponga rojo
	public TrafficLight() {
		this.trafficLightState = new Rojo();
	}
	
	public TrafficLight(TrafficLightState trafficLightState) {
		super();
		this.trafficLightState = trafficLightState;
	}
	
	public TrafficLightState getTrafficLightState() {
		return trafficLightState;
	}
	
	public void setTrafficLightState(TrafficLightState trafficLightState) {
		this.trafficLightState = trafficLightState;
	}
	
	public void show() {
		this.trafficLightState.show();
		this.trafficLightState = this.trafficLightState.nextState();
	}
	
	public TrafficLightState switchOn() {
		
	}
}
