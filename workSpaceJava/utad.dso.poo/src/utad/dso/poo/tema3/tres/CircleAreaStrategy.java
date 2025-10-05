package utad.dso.poo.tema3.tres;

import utad.dso.tema3.dos.AreaStrategy;

public class CircleAreaStrategy implements AreaStrategy {

	@Override
	public Double calcularArea(Double parametro) {
		return Math.PI*Math.pow(parametro, 2);
	}

}