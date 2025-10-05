package casoDeUsoPatronObserver;

public interface PullPushModelObservable {
	
	/*Métodos interfaz para observable*/
    void attach(PullPushObserver Observador);
	void dettach(PullPushObserver Observador);
	void notifyObservers();
	
}
