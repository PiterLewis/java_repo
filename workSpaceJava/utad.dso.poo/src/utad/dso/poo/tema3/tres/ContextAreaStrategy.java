package utad.dso.poo.tema3.tres;

import utad.dso.tema3.dos.AreaStrategy;

public class ContextAreaStrategy{
	private final AreaStrategy areaInterfaz;
	
	public ContextAreaStrategy(AreaStrategy areaInterfaz) {
		this.areaInterfaz = areaInterfaz;
	}
	public Double calcularArea(double parametro) {
		// llamamos al metodo de la interfaz
		return areaInterfaz.calcularArea(parametro);
	}

}
