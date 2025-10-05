package utad.dso.poo.tema3.tres;

import utad.dso.tema3.dos.CircleAreaStrategy;

public class Circulo {
	
	private final Double radius;
	private final Double area;
	
	public Circulo() {
		this(8.45);
	}
	public Circulo(Double radius) {
		this.radius = radius;
		this.area = new ContextAreaStrategy(new CircleAreaStrategy()).calcularArea(radius);
	}
	public Double getRadius() {
		return radius;
	}
	
	@Override
	public String toString() {
		return "Circulo [radius=" + radius + ", area=" + area + "]";
	}
}
