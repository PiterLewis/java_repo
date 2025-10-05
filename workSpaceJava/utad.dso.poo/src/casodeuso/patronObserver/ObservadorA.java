package casodeuso.patronObserver;

public class ObservadorA implements Observadores{
	@Override
	public void notificar(String mensaje) {
		System.out.println("Observador 2 fue notificado" + mensaje);
	}
}
