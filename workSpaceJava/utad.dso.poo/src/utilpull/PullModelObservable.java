package utilpull;

import java.util.Observable;
/**
 * Modelo observable 'concreto' especializado de java.util.Observable
 * que aplica protocolo Pull
 *
 * @author  Miguel Ángel Mesas Uzal
 * fecha:   2022-2023
 *
 */
@SuppressWarnings("deprecation")
public class PullModelObservable extends Observable {
	public static final String DEFAULT_STATE = "N/A";
	protected String weatherState; //variable de estado
	public PullModelObservable() {
		this(PullModelObservable.DEFAULT_STATE);
	}
	public PullModelObservable(String weatherState) {
		super();
		this.weatherState = weatherState;
	}
	public String getWeatherState() {
		return weatherState;
	}
	public void setWeatherState(String weatherState) {
		this.weatherState = weatherState;
		this.setChanged();
		this.notifyObservers(); 
		//similar a com/utad/inso/diso/observer/pull/PullSubject.java
	} 
}
