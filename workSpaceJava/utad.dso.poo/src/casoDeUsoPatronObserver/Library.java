package casoDeUsoPatronObserver;

public class Library {
	
	//alarma de libro para su gestion
	private BookAlarm librito;
	
	//constructor sin parámetros para asignar
	public Library() {
		this.librito = new BookAlarm();
	}
	//constructor asigna alarma
	public Library(BookAlarm librito) {
		this.librito = librito;
	}	
	// metodo que "devuelve libro"
	public void devolverLibrito(Book book) {
		System.out.println("Se devuelve el librin...");
		librito.setBook(book);
	}
	
	public BookAlarm getLibrito() {
		return librito;
	}
	public void setLibrito(BookAlarm librito) {
		this.librito = librito;
	}
	
}
