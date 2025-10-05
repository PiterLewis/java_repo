package casoDeUsoPatronState;

//estado cuando el libro ha sido recogido por el usuario
public class CursedState implements LoanState {
    private Loan loan; //referencia al prestamo

    @Override
    public void devolve() {
        loan.setStrategy(new FinishedPushNotificationStrategy());
        loan.getStrategy().sendNotification(loan.getUser(), loan);
        loan.updateObservers();
        loan.setState(new FinalizedState()); //pasa a finalizado al devolver
    }

    @Override
    public void admit() {
        //ya fue admitido antes
    }

    @Override
    public void collect() {
        //ya fue recogido
    }

    @Override
    public void setLoan(Loan loan) {
        this.loan = loan;
    }
}