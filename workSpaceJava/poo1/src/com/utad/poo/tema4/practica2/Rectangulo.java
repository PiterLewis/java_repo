package com.utad.poo.tema4.practica2;

public class Rectangulo extends GeometricFigure {

	private Integer base;
	private Integer altura;
		
	public Rectangulo(String tag,Integer base,Integer altura){
		super(tag);
		this.altura=altura;
		this.base=base;
	}

	public Integer getBase() {
		return this.base;
	}

	public void setBase(Integer base) {
		this.base = base;
	}

	public Integer getAltura() {
		return this.altura;
	}

	public void setAltura(Integer altura) {
		this.altura = altura;
	}

	@Override
	public String getFigureType() {
		return "Rectangulo";
	}

	@Override
	public Double area() {
		return (double) this.base*this.altura;
	}

	@Override
	public void drawTxt() {
		for(int i=0;i<this.base;i++) {
			for(int j=0;j<this.altura;j++) {
				System.out.print(" * ");
				
			}
			System.out.println();
		}
	}
	
	
}
/*public class Rectangulo extends GeometricFigure{
	
	
	//EJERCICIO TIPICO DE EXAMEN
	
	private Integer base;
	private Integer altura;
	
	
	public Rectangulo(String tag, Integer base, Integer altura) {
		//primer linea del cuerpo del constructor es super
		super(tag);
		this.altura = altura;
		this.base = base;
	}


	public Integer getBase() {
		return this.base;
	}

	public void setBase(Integer base) {
		this.base = base;
	}

	public Integer getAltura() {
		return this.altura;
	}

	public void setAltura(Integer altura) {
		this.altura = altura;
	}

	@Override
	public String getFigureType() {
		return "Rectangulo";
	}

	@Override
	public Double area() {
		return (double) this.base*this.altura;
	}

	@Override
	public void drawTxt() {
		for(int i=0;i<this.base;i++) {
			for(int j=0;j<this.altura;j++) {
				System.out.print(" * ");
				
			}
			System.out.println();
		}
	}
	
	
}
*/