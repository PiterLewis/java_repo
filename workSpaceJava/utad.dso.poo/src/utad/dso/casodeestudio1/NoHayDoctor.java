package utad.dso.casodeestudio1;

public class NoHayDoctor implements Consulta{
	
	/*Estrategia número 3 y "por defecto" */
	@Override
	public String examinarNinios() {
		return "No hay doctor lo siento ";	
	}

	@Override
	public String enviarFactura() {
		return "No hay doctor para enviar factura";
		
	}

	@Override
	public String enviarResultado() {
		return "No hay resultado para enviar"; 
		
	}
	
}
