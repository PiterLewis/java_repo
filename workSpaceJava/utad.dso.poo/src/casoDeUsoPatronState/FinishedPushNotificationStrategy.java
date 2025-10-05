package casoDeUsoPatronState;

import java.time.LocalDate;

//estrategia para notificar cuando el libro ha sido devuelto
public class FinishedPushNotificationStrategy implements NotificationStrategy {

    @Override
    public void sendNotification(LibraryUser user, Loan loan) {
        LocalDate returnDate = loan.getCreationDate(); //se usa la fecha de creacion como referencia
        Book book = loan.getBook();

        System.out.println("Notification to user : " + user.getName()
                + ", library loan returned on " + returnDate + "," + book);
    }
}
