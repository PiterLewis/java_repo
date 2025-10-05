package com.utad.poo.practica;

//dibujar un ajedrez a modo de consola
public class Ejercicio3 {
	
	public static final String C = "C";
	public static final String O = "O";
			
	public static void main(String[] args) {
		for(int i = 0; i<8; i++) {
			for(int j = 0; j< 8; j++) {
				if((j+i)%2 ==0) {
					System.out.print(C);
				}else {
					System.out.print(O);
				}
			}
			System.out.print("\n");
		}
	}
}
