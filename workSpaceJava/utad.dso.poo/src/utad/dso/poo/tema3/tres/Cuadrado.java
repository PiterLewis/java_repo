package utad.dso.poo.tema3.tres;

import utad.dso.tema3.dos.SquareAreaStrategy;

public class Cuadrado implements GeometricArea{
	//atributos
	private final Double side;
	private final Double area;
	
	public Cuadrado() {
		this(8.45);
	}
	public Cuadrado(Double side) {
		this.side = side;
		this.area= new ContextAreaStrategy(new SquareAreaStrategy()).calcularArea(this.side);
	}
	public Double getSide() {
		return side;
	}
	
	@Override
	public String toString() {
		return "Cuadrado [side=" + side + ", area=" + area + "]";
	}
	
	public Double getArea() {
		return this.area;
	}
	@Override
	public Double calcularArea(Double parametro) {
		return parametro*parametro;
	}
	
}
