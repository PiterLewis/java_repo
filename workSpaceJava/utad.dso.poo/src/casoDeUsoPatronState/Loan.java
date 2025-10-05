package casoDeUsoPatronState;

import java.time.LocalDate;
import java.util.*;

//esta clase representa un prestamo en la biblioteca, creo que en el ejemplo es libraryloanrequestcontrext o algo así pero vi más claro llamarlo loan o prestamo
public class Loan implements PullPushModelObservable {
    
	private LoanState loanT; //estado actual del prestamo
    private LibraryUser user; //usuario que hace el prestamo
    private LocalDate creationDate; //fecha en la que se creo el prestamo
    private LocalDate pickupDate; //fecha en la que se recoge el libro
    private Book book; //libro prestado
    private NotificationStrategy strategy; //forma de notificar
    private final List<PullPushObserver> observers = new ArrayList<>(); //lista de observadores (usuarios)

    //constructor que pone el estado inicial del prestamo
    public Loan(LoanState loanT) {
        setState(new CreatedState());
        this.strategy = new PushNotificationStrategy();
    }

    //constructor usado en el test
    public Loan(Library library, Book book, LibraryUser user) {
        setState(new CreatedState());
        this.strategy = new PushNotificationStrategy();
        this.book = book;
        this.user = user;
        this.creationDate = LocalDate.of(2023, 3, 27);
        this.pickupDate = LocalDate.of(2023, 3, 27);
        addObserver(user);
    }

    public void setStrategy(NotificationStrategy strategy) {
        this.strategy = strategy;
    }

    public NotificationStrategy getStrategy() {
        return strategy;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public void setState(LoanState loanT) {
        this.loanT = loanT;
        this.loanT.setLoan(this); //le decimos al estado a quien pertenece
    }

    public LoanState getLoanT() {
        return loanT;
    }

    public LibraryUser getUser() {
        return user;
    }

    public void setUser(LibraryUser user) {
        this.user = user;
        addObserver(user);
    }

    public LocalDate getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(LocalDate creationDate) {
        this.creationDate = creationDate;
    }

    public LocalDate getPickupDate() {
        return pickupDate;
    }

    public void setPickupDate(LocalDate pickupDate) {
        this.pickupDate = pickupDate;
    }

    public void addObserver(PullPushObserver o) {
        observers.add(o);
    }

    public void removeObserver(PullPushObserver o) {
        observers.remove(o);
    }

    //llama al update() de todos los observadores
    @Override
    public void updateObservers() {
        for (PullPushObserver o : observers) {
            o.update(this, null);
        }
    }
}