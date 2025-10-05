package utad.poo.tema3.uno;

//Estrategia 1 implementa interfaz
public class PagoConTarjeta implements Pagar{
	
	//metodo
	@Override
	public void hacerPago() {
		System.out.println("Pagando con Tarjeta");
	}
}
