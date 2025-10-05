package casoDeUsoPatronState;

//interfaz que define lo que puede hacer un prestamo segun su estado
public interface LoanState {
    void admit(); //cuando se aprueba
    void collect(); //cuando se recoge
    void devolve(); //cuando se devuelve
    void setLoan(Loan loan); //para saber a que prestamo pertenece
}