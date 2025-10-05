package casoDeUsoPatronObserver;

public class Compras implements PullPushObserver {

	@Override
	public void notificar(PullPushModelObservable observable, Object o) {
		//casting
		//y se pueda acceder a sus atributos
		System.out.println(o);
		if(observable instanceof BookAlarm alarma){
            System.out.println("Compras actualizado con estado : " + alarma.getState());
		}
	}

}
