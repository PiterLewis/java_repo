package utad.dso.casodeestudio1;

public class Guarderia {
	/* Composición -> */
	private Consulta pasar;
	
	public Guarderia(){
		/* Constructor por defecto, asigna la estrategia */
		this(new NoHayDoctor());
	}
	
	public Guarderia(Consulta pasar) {
		/* Le pasamos estrategia que queramos */
		this.pasar=pasar;
	}
	
	public void analisisGeneral() {
		/* Imprime todos los métodos de la interfaz */
		System.out.println(pasar.examinarNinios());
	    System.out.println(pasar.enviarFactura());
	    System.out.println(pasar.enviarResultado());
	}

	public void setPasar(Consulta pasar) {
		/* Método para setear otra estrategia */
		this.pasar = pasar;
	}
	
	
}
