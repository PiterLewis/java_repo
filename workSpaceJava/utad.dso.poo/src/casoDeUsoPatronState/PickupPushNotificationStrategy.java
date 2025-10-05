package casoDeUsoPatronState;

import java.time.LocalDate;

//estrategia para notificar cuando el usuario recoge el libro
public class PickupPushNotificationStrategy implements NotificationStrategy {

    @Override
    public void sendNotification(LibraryUser user, Loan loan) {
        LocalDate pickupDate = loan.getPickupDate();
        int daysToReturn = user.getUserType().getLoanDays();//accedemos al valor del enum para ver los días
        LocalDate returnDate = pickupDate.plusDays(daysToReturn);

        System.out.println("Notification to user : " + user.getName()
                + ", library loan pickup on " + pickupDate
                + ", due date to return " + returnDate + " days(" + daysToReturn + ")");
    }
}
