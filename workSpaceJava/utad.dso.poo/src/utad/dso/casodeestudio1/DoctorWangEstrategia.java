package utad.dso.casodeestudio1;

public class DoctorWangEstrategia implements Consulta{
	
	/*Añadimos todos los métodos de la interfaz y los sobreescribimos (WANG)*/
	@Override
	public String examinarNinios() {
		return"WANG 👲🏼, examinó un niño";
		
	}

	@Override
	public String enviarFactura() {
		return "Factura -> WANG";
	}

	@Override
	public String enviarResultado() {
		return "Resultado -> OK WANG";
	}
	
	
}
