package casoDeUsoPatronState;

//estado final del prestamo, ya se devolvio el libro
public class FinalizedState implements LoanState {
    private Loan loan;

    @Override
    public void admit() {
        //no se puede admitir, ya esta finalizado
    }

    @Override
    public void collect() {
        //no se puede recoger, ya esta finalizado
    }

    @Override
    public void devolve() {
        //ya fue devuelto
    }

    @Override
    public void setLoan(Loan loan) {
        this.loan = loan;
    }
}