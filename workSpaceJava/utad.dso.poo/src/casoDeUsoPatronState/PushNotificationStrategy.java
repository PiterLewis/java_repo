package casoDeUsoPatronState;

//estrategia por defecto para notificar cosas genericas
public class PushNotificationStrategy implements NotificationStrategy {

    @Override
    public void sendNotification(LibraryUser user, Loan loan) {
        System.out.println("Notification to user : " + user.getName()
                + ", generic library notification.");
    }
}