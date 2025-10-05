package com.utad.poo.tema4.practica2;

public class Cuadrado extends Rectangulo {

	public Cuadrado(String tag, Integer lado) {
		super(tag,lado,lado);
	}
	@Override
	public String getFigureType() {
		return "Cuadrado";
	}
	
}
