package utad.dso.casodeestudio1;

public class DoctorFongEstrategia implements Consulta{
	
	/*Añadimos todos los métodos de la interfaz y los sobreescribimos (FONG)*/
	@Override
	public String examinarNinios() {
		return"FONG 🧙🏼‍♂️, examinó un ninio 👶🏼";
	}
	
	@Override
	public String enviarFactura() {
		return "Se envió la factura";
	}

	@Override
	public String enviarResultado() {
		return "El resultado es -> FONG";
	}

}
