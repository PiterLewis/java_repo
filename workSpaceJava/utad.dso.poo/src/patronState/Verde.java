package patronState;

public class Verde implements TrafficLightState{
	public void show() {
		System.out.println("Verde");
	}
    public TrafficLightState nextState() {
        return new Ambar(); // Después del verde viene el amarillo
    }

}
