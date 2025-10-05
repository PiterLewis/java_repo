package com.utad.poo.tema5;

import java.util.List;

public class Senador extends Legislador {
	public Senador(String nombre, String provincia, Integer edad, String formacion) {
		super(nombre, provincia, edad, formacion);
	}
	
	public String camaraEnQueTrabaja() {
		return "Congreso de los diputados";	
	}
	
	public static void main(String[] args) {
		Diputado diputado = new Diputado("Ken", "Kentucky", 33, "Ciencias politicas");
		Senador senador = new Senador("Lewis", "South Carolina", 43, "Filosofia");
	
		List<Legislador> legislador = new arraylist<Legislador>();
		legislador.add(senador);
		legislador.add(diputado);
		
		for(int i =0; i<legislador.size(); i++) {
			System.out.println(legislador.get(i).nombre + "-" + legislador.get(i).camaraEnQueTrabaja());
		}
		
		for(Legislador : legislador)
	
	
}
