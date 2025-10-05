package casoDeUsoPatronObserver;
import java.util.ArrayList;
import java.util.List;

// La alarma del libro es el Observable
// pues notifica a los observadores( biblio...) de su estado

public class BookAlarm implements PullPushModelObservable{
	
	// lista de observadores + libro 
	private final List<PullPushObserver> observadoresLista = new ArrayList<>();
	private Book book;
	/*Métodos heredados que nos permiten aniadir, quitar y notificar*/
	
	
	@Override
	public void attach(PullPushObserver Observador) {
		observadoresLista.add(Observador);
	}

	@Override
	public void dettach(PullPushObserver Observador) {
		observadoresLista.remove(Observador);
	}

	@Override
	public void notifyObservers() {
		//recorremos la lista con un for each y llamamos a notificar
		for(PullPushObserver observadores : observadoresLista) {
			observadores.notificar(this, book);
		}
		
	}
	
	//gter y sters
	public ESTADO getState() {
		return book.getState();
	}

	public void setBook(Book book) {
		this.book = book;
		if(book.getState() == ESTADO.MALESTADO || book.getState() == ESTADO.SELOCOMIOELPERRO) {
			System.out.println("Alarma!! : Libro devuelto en mal Estado " + book.getState());
			notifyObservers();
		}else {
			System.out.println("Libro devuelto OK " + book.getState());
		}
	}
	
	
}
