package patronState;

public interface TrafficLightState {
	void show();
	TrafficLightState nextState();
	
}
