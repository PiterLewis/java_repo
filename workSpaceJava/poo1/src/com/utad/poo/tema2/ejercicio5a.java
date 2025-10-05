package com.utad.poo.tema2;

import java.util.Scanner;

public class ejercicio5a {
	public static final double PI = 3.1416;
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		//final double PI = 3.1416;
		double radio = 0; 
		double area;
		System.out.printf("Escribe el radio del circulo\n", radio);
		radio = scanner.nextDouble();
		area = ejercicio5a.PI*radio*radio;
		System.out.printf("El area del circulo es : %4f\n", area);
		scanner.close();
	}
}
