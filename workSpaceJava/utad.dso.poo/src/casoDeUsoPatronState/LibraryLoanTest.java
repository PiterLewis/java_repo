package casoDeUsoPatronState;

public class LibraryLoanTest {
	public static void main(String[] args) {
		LoansLibrary library = new LoansLibrary();
		//libro reciclado ya de otros patrones
		Book bookGood = new Book("Gang of four Design patterns", "Gang of four", BookState.ESTABIEN);
		//usuario 1 miguel angle -> profesor
		LibraryUser professor = new LibraryUser("MA", "miguel.mesas@u-tad.com", true, UserType.PROFESOR);
		
		//usuario2, ines -> alumno
		LibraryUser student = new LibraryUser("Inés", "ines@live.u-tad.com", true, UserType.ALUMNO);

		Loan professorLoanRequest = new Loan(library, bookGood, professor);
		Loan studentLoanRequest = new Loan(library, bookGood, student);

		//primera fase, admision
		library.processLibraryLoan(studentLoanRequest);    // Inés → admit
		library.processLibraryLoan(professorLoanRequest);  // MA → admit

		//segunda fase recoger 
		library.processLibraryLoan(professorLoanRequest);  // MA → pickup
		library.processLibraryLoan(studentLoanRequest);    // Inés → pickup

		//tercera fase devolver 
		library.returnBook(studentLoanRequest.getBook(), studentLoanRequest);   // Inés → return
		library.returnBook(professorLoanRequest.getBook(), professorLoanRequest); // MA → return
	}
}
