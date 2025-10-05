package utad.dso.ObserverActividad;

public interface Sujeto {
	void attach(Observer observer);
	void dettach(Observer observer);
	void notifyObservers();
}
