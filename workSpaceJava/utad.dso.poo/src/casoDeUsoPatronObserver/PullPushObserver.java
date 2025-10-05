package casoDeUsoPatronObserver;

public interface PullPushObserver {
	//metodos de observadores
    void notificar(PullPushModelObservable observable, Object o);
}
