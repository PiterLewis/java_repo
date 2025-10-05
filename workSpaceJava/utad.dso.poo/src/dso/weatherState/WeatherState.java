package dso.weatherState;
import java.util.*;

public class WeatherState extends Observable {
	public static final String ESTADO_DF = "N/A";
	protected String weather;

	public WeatherState() {
		this("N/A"); // <-- ERROR: estaba llamando a sí mismo con this() en bucle
	}

	public WeatherState(String weather) {
		this.weather = weather;
	}

	public void setWeather(String weather) {
		this.weather = weather;
		setChanged();           // avisa que hubo un cambio
		notifyObservers(weather); // notifica a los observers
	}

	public String getWeather() {
		return this.weather;
	}



}
