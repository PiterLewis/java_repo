package casoDeUsoPatronState;

//interfaz para observar cambios en el sujeto
public interface PullPushObserver {
    void update(PullPushModelObservable observable, Object o); //recibe notificacion
}