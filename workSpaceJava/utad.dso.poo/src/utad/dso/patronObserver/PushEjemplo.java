package utad.dso.patronObserver;

public class PushEjemplo {
	public static void main(String[] args) {
		SensorTemperatura sensor = new SensorTemperatura();
		
		AppMovil app1 = new AppMovil("App de Santi");
		AppMovil app2 = new AppMovil("App de x ");
		
		sensor.addObserver(app1);
		sensor.addObserver(app2);
		
		sensor.setTemperatura(25.5);
		sensor.setTemperatura(30.0);
		
	
	}
}
