package casoDeUsoPatronState;

import java.time.LocalDate;

//estado cuando el prestamo ya fue admitido y se puede recoger
public class AdmittedState implements LoanState {
    private Loan loan; //referencia al prestamo

    @Override
    public void collect() {
        LocalDate today = loan.getPickupDate();
        LocalDate pickupDeadline = loan.getCreationDate().plusDays(2);

        if (!today.isAfter(pickupDeadline)) {
            loan.setStrategy(new PickupPushNotificationStrategy());
            loan.getStrategy().sendNotification(loan.getUser(), loan);
            loan.updateObservers();
            loan.setState(new CursedState()); //si esta en plazo pasa a recogido
        } else {
            loan.setStrategy(new PushNotificationStrategy());
            loan.getStrategy().sendNotification(loan.getUser(), loan);
            loan.updateObservers();
            loan.setState(new RejectedState()); //si se pasa el plazo se rechaza
        }
    }

    @Override
    public void admit() {
        //ya esta admitido
    }

    @Override
    public void devolve() {
        //no se puede devolver antes de recoger
    }

    @Override
    public void setLoan(Loan loan) {
        this.loan = loan;
    }
}