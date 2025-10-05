package com.utad.poo.tema2;

import java.util.Scanner;

public class Ejercicio3{
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int numero1;
		int numero2;
		int numero3;
		int multi;
		
		System.out.printf("Escriba el primer numero: \n");
		
		numero1 = scanner.nextInt();
		
		System.out.printf("Escriba el segundo numero: ");
		
		numero2 = scanner.nextInt();
		
		System.out.printf("Escribe el tercero ");
		
		numero3 = scanner.nextInt();
		
		multi = (numero1 * numero2) * numero3;
		
		System.out.printf("multi del %d , %d, y %d   es %d\n", numero1,numero2,numero3, multi);
		
		scanner.close();
		
	}
	
}
