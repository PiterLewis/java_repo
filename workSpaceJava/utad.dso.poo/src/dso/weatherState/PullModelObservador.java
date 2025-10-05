package dso.weatherState;

import java.util.Observable;
import java.util.Observer;

public class PullModelObservador implements Observer {

	@Override
	public void update(Observable o, Object arg) {
		// lógica de actualización
		System.out.println("Observador actualizado con: " + arg);
	}
}
