package casoDeUsoPatronState;

//interfaz para definir diferentes formas de enviar notificaciones
public interface NotificationStrategy {
    void sendNotification(LibraryUser user, Loan loan); //envia una notificacion
}