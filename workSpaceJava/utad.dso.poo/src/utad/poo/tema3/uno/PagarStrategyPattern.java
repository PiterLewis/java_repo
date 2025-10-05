package utad.poo.tema3.uno;

// como si fuera el main
public class PagarStrategyPattern {
	public static void main(String[] args) {	
		Pagar metodoPago = new PagoConEfectivo();
		FormaDePago pagar = new FormaDePago(metodoPago);
		pagar.hacerPago();
	}
}
