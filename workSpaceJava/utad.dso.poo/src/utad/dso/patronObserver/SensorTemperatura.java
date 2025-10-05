package utad.dso.patronObserver;
import java.util.*;
//SUJETO OBSERVABLE NO HEREDA NI IMPLEMENTA NADA
public class SensorTemperatura {
	private final List<Observer> observers = new ArrayList<>();
	private double temperatura;
	
	//función para añadir un observer a tu lista de observadores
	public void addObserver(Observer observer) {
		//añadimos a la lista un observador
		observers.add(observer);
	}
	public void setTemperatura(double temperatura) {
		this.temperatura= temperatura;
		notificarObservers(); // Función para notificar a los observadores cuando cambia la tª.
	}
	/*
	PARA EL PULL METEMOS OTRO METODO
	public String getTemperatura(){
		return noticia;
	} 
	 */
	
	public void notificarObservers() {
		for(Observer observer: observers) {
			observer.actualizar(temperatura); // PUSH, enviamos la temperatura
			/* METODO PULL 👇🏼*/
			// observer.actualizar();
			// 
		}
	}
}
