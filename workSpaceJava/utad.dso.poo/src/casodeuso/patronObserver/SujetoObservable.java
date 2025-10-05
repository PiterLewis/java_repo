	package casodeuso.patronObserver;
	import java.util.ArrayList;
	import java.util.List;
	public class SujetoObservable {
		//MUY IMPORTANTE, La lista es del tipo de la INTERFAZ, no de las clases.

		List<Observadores> lista1 = new ArrayList<>();

		void aniadirObservador(Observadores o) {
			lista1.add(o);
		}

		void eliminarObservador(Observadores o) {
			lista1.remove(o);
		}

		void notificarObservadores(String mensaje) {
			for(Observadores i: lista1) {
				i.notificar(mensaje);
			}
		}

	}
