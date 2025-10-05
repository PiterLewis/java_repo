package casoDeUsoPatronState;

import java.time.LocalDate;

//estrategia para notificar cuando se admite el prestamo
public class CreatedPushNotificationStrategy implements NotificationStrategy {

    @Override
    public void sendNotification(LibraryUser user, Loan loan) {
        LocalDate creationDate = loan.getCreationDate();
        LocalDate pickupLimit = creationDate.plusDays(2); //tiene 2 dias para recoger

        System.out.println("Notification to user : " + user.getName()
                + ", library loan admitted on " + creationDate
                + ", due date to pickup " + pickupLimit);
    }
}