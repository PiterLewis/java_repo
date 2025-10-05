package casoDeUsoPatronState;

//esta clase representa la biblioteca que gestiona los prestamos
public class LoansLibrary extends Library {

    public LoansLibrary() {
        super();
    }

    //metodo para devolver un libro
    public void returnBook(Book book, Loan loan) {
        loan.setBook(book);
        loan.getLoanT().devolve();
    }

    //procesa el prestamo segun su estado
    public void processLibraryLoan(Loan loan) {
        if (loan.getLoanT() instanceof CreatedState) {
            loan.getLoanT().admit();
        } else if (loan.getLoanT() instanceof AdmittedState) {
            loan.getLoanT().collect();
        } else if (loan.getLoanT() instanceof CursedState) {
            loan.getLoanT().devolve();
        }
    }
}