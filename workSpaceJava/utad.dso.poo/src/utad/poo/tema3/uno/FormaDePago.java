package utad.poo.tema3.uno;

public class FormaDePago {
	//contexto, contiene la interfaz
	private final Pagar pagar;
	public FormaDePago(Pagar pagar) {
		this.pagar= pagar;
	}
	
	public void hacerPago() {
		//llamamos al metodo de la interfaz
		pagar.hacerPago();
	}
}
