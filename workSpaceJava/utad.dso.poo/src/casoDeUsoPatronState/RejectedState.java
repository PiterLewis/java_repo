package casoDeUsoPatronState;

public class RejectedState implements LoanState{
	private Loan loan;

	@Override
	public void admit() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void devolve() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void collect() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void setLoan(Loan loan) {
		this.loan = loan;
		
	}

}
