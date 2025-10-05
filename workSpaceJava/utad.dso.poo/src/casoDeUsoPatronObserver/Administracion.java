package casoDeUsoPatronObserver;
//obs1 implementa interfaz para observadores
public class Administracion implements PullPushObserver{

	@Override
	public void notificar(PullPushModelObservable observable, Object o) {		
		//casting 
		//y se pueda acceder a sus atributos
		System.out.println(o); //para imprimir el toString de cada libro
		if(observable instanceof BookAlarm alarma){
            System.out.println("Administración actualizado con estado : " + alarma.getState());
		}
	}

}
