package utad.dso.patronObserver;

// OBSERVADOR IMPLEMENTA LA INTERFAZ DE OBSERVER
public class AppMovil implements Observer{
	private final String nombre;
	
	public AppMovil(String nombre) {
		this.nombre= nombre;
	}
	
	@Override
	public void actualizar(double temperatura) {
		/*
		 PARA PULL NECESITAS LLAMAR AL GETTER DE LA NOTICIA
		 public void actualizar(){
		 	double temp = sensor.getTemperatura();
		 	System.out.println(nombre + "temperatura recibida" + temp);
		 }
		 */
		System.out.println(nombre + "temperatura recibida" + temperatura + "cº");
	}
	
}
