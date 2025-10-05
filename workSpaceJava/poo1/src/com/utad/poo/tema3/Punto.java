package com.utad.poo.tema3;

public class Punto {
	
	public static final Integer DEFAULT_VALUE =0;
	
	private Integer x;
	private Integer y;
	private Boolean desplazado;
	public Punto(){
		this(Punto.DEFAULT_VALUE);
	}
	public Punto(Integer x){
		this(x,Punto.DEFAULT_VALUE);
	}
	public Punto(Integer x,Integer y){
		this.x=x;
		this.y=y;
		this.desplazado=false;
	}
	public Integer getX(){
		
		return this.x;
	}
	
	public void setX(Integer x){
		
		this.x=x;
		
	}
	public Integer getY() {
		return this.y;
	}
	public void setY(Integer y) {
		this.y = y;
	}
	
	public String toString() {
		return "Punto [x=" + this.x + ", y=" + this.y +" "+this.desplazado+ "]";
	}
	
	/*public String toString() {
		
		return "[Punto x="+this.x+" y="+this.y+" ]";
	}
	lo vamos a hacer automatico con click derecho source y */ 
	
	public void  moverseHastaElPunto(Punto punto) {
		this.x=punto.x;
		this.y=punto.y;
		this.desplazado=true;
	}
	
	public static void main(String[] args){
		
		Punto punto=new Punto();
		Punto punto1=new Punto(2);
		Punto punto2=new Punto(3,4);
		
		System.out.println(punto);
		System.out.println(punto1);
		System.out.println(punto2);
		punto.moverseHastaElPunto(punto2);
		System.out.println("Desplazo "+punto);
	}
	
}