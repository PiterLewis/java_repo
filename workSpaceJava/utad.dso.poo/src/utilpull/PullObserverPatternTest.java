package utilpull;

import java.util.Observer;
/**
 * Clase Test Observer pattern según diseño java.util con protocolo Pull
 *
 * @author  Miguel Ángel Mesas Uzal
 * fecha:   2022-2023
 *
 */
@SuppressWarnings("deprecation")
public class PullObserverPatternTest {
	public static void main(String[] args) {
		PullModelObservable model = new PullModelObservable();
		Observer observerRadio = new PullModelObserver("Radio channel");
		Observer observerTv = new PullModelObserver("TV channel");
		//TODO Crear un observador 'Chat channel' y añadirlo al modelo observable
		Observer observerChat = new PullModelObserver("Chat channel");
		model.addObserver(observerRadio);
		model.addObserver(observerTv);
		model.addObserver(observerChat);
		
		model.setWeatherState("It's bright and sunny...Let's play football!!");
		model.setWeatherState("It's raining Heavily!..Let’s play GO game!!");
	}
}
