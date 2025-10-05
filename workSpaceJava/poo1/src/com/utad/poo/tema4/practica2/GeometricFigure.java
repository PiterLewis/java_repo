package com.utad.poo.tema4.practica2;



public abstract class GeometricFigure implements Figure {
	
	protected String tag;
	
	public GeometricFigure(String tag) {
		this.tag=tag;
	}
	
	public void setTag(String tag) {
		this.tag = tag;
	}

	public String getTag() {
		return this.tag;
	}

	public  abstract Double area();
	
	public abstract void drawTxt();
		
	public void printDescription() {
		System.out.println("[ Tag: "+ this.tag + " ]");
		System.out.println("[ Figure type: "+ this.getFigureType() +" ]");
		System.out.println("[ Area: "+ this.area()+" ]");
	}
}
/*
//abstract quiere decir que no es instanciable
public abstract class GeometricFigure implements Figure{
	
	//si una clase es de tipo abstracto, atributos protected
	protected String tag;
	
	public GeometricFigure() {
		this.tag = tag;
	}
	

	
	public String getTag() {
		return this.tag;
	}

	public void setTag(String tag) {
		this.tag = tag;
	}
	
	public abstract Double area();
	
	//aquello que no tiene cuerpo es abstracto
	public abstract void drawTxt();
	
	
	public void printDescription() {
		System.out.println("[Tag: " + this.tag + " ]");
		System.out.println("[Figure type : "+ this.getFigureType() + "]");
		System.out.println("[Area : " + this.area()+ "]");
		
	}

	
	
}
*/