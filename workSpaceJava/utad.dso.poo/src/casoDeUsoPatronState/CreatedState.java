package casoDeUsoPatronState;

//estado inicial del prestamo, cuando aun no ha sido admitido
public class CreatedState implements LoanState {
    private Loan loan; //referencia al prestamo

    @Override
    public void admit() {
        if (loan.getUser().isActive()) {
            loan.setStrategy(new CreatedPushNotificationStrategy());
            loan.getStrategy().sendNotification(loan.getUser(), loan);
            loan.updateObservers();
            loan.setState(new AdmittedState()); //si esta activo pasa a admitido
        } else {
            loan.setStrategy(new PushNotificationStrategy());
            loan.getStrategy().sendNotification(loan.getUser(), loan);
            loan.updateObservers();
            loan.setState(new RejectedState()); //si no, va a rechazado
        }
    }

    @Override
    public void devolve() {
        //no se puede devolver en este estado
    }

    @Override
    public void collect() {
        //no se puede recoger en este estado
    }

    @Override
    public void setLoan(Loan loan) {
        this.loan = loan;
    }
}
