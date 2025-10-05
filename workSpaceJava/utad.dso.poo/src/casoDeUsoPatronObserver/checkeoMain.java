package casoDeUsoPatronObserver;

public class checkeoMain {
	public static void main(String[] args) {
		
		//Instanciamos el observable
		Library libreria = new Library();
		
		//to-do instanciamos los observadores
		PullPushObserver stock = new Stock();
		PullPushObserver admin = new Administracion();
		PullPushObserver compras = new Compras();
		
		//to-do provocamos que los deps se suscriban a la alarma
		libreria.getLibrito().attach(stock);
		libreria.getLibrito().attach(compras);
		libreria.getLibrito().attach(compras);
		
		Book bookBad = new Book("Programar sin patrones", "desssssconocido", ESTADO.SELOCOMIOELPERRO);
		Book bookGood = new Book("Gang of four Design Patterns", "Erich Gamma, Richard Helm", ESTADO.ESTABIEN);
		
		//to-do provocamos que el dept de compras se desuscriba
		libreria.getLibrito().dettach(compras);
		
		//devolvemos los libros a la librería
		System.out.println("Alarma notificada bajo protocolo PULL-PUSH");
		libreria.devolverLibrito(bookGood);
		libreria.devolverLibrito(bookGood);
		
		//to-do provoca que el departamento de compras borre su suscripción
		System.out.println("Alarma vuelve a notificar mediante PULL-PUSH");
		Book otherBookBad = new Book("Programar sin pensar", "desconocido", ESTADO.MALESTADO);
		
		libreria.devolverLibrito(otherBookBad);
		
		/*  for loop para hacer la mitad en mal estado y la otra TEST
		mitad en buen estado
		for(int i = 1; i< 5; i++){
			System.out.println(i + "ª devolución");
			if(i % 2 == 0){
				biblioteca.devolverLibrito(ESTADO.SELOCOMIOELPERRO);
			}else{
				biblioteca.devolverLibrito(ESTADO.ESTABIEN);
			}
		}
		
		
		alarma.notifyObservers();
		alarma.setState(ESTADO.NILOABRIO);
		
	}
	*/
	}
	
}
