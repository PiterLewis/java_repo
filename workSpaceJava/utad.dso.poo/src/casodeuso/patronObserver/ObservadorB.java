package casodeuso.patronObserver;

//Ejemplo de observador Pendiente al cambio
public class ObservadorB implements Observadores{
	
	// FUNCION a la que llamamos desde notifyObservers.
	@Override
	public void notificar(String mensaje) {
		System.out.println("Observador numero 1 fue notificado" + mensaje);
	}
	
}
