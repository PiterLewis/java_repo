package casoDeUsoPatronObserver;

public class Stock implements PullPushObserver{

	@Override
	public void notificar(PullPushModelObservable observable, Object o) {
		System.out.println(o);
	
		//casting
		//y se pueda acceder a sus atributos
		if(observable instanceof BookAlarm alarma){
            System.out.println("Stock actualizado con estado : " + alarma.getState());
		}
	}

}
