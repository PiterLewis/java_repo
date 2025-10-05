package utad.dso.tema3.dos;

public class ContextAreaStrategy {
	private final AreaStrategy areaInterfaz;
	
	public ContextAreaStrategy(AreaStrategy areaInterfaz) {
		this.areaInterfaz = areaInterfaz;
	}
	public Double calcularArea(double parametro) {
		// llamamos al metodo de la interfaz
		return areaInterfaz.calcularArea(parametro);
	}
	
}
