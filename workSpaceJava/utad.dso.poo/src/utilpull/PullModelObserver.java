package utilpull;

import java.util.Observable;
import java.util.Observer;
/**
 * Observador Pull como observador declarado en java.util.Observer
 *
 * @author  Miguel Ángel Mesas Uzal
 * fecha:   2022-2023
 *
 */
@SuppressWarnings("deprecation")
public class PullModelObserver implements Observer {
	protected String name;

	public PullModelObserver(String name) {
		super();
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void update(Observable observable, Object arg) {
		// TODO El observador se debe asegurar el tipo concreto 
		// de modelo observable 
		
		  if (observable instanceof PullModelObservable pullModelObservable) {
              System.out.println("[Pull protocol "+this.name + "] "+
				  pullModelObservable.getWeatherState()); 
		  }
	}
}
