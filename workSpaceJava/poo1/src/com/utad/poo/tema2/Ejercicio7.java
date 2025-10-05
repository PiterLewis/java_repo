package com.utad.poo.tema2;

import java.util.Scanner;

public class Ejercicio7 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int numero1;
		System.out.printf("Escribe el numero\n");
		numero1 = scanner.nextInt();
		
		if(numero1 % 2 == 0) {
			System.out.println("el numero es par");
		}else {
			System.out.println("el numero es impar");
		}
	}
}
