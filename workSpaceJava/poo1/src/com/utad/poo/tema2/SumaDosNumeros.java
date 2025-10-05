package com.utad.poo.tema2;

import java.util.Scanner;

public class SumaDosNumeros{
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int numero1;
		int numero2;
		int suma;
		
		System.out.printf("Escriba el primer numero: \n");
		
		numero1 = scanner.nextInt();
		
		System.out.printf("Escriba el segundo numero: ");
		
		numero2 = scanner.nextInt();
		
		suma = numero1 + numero2;
		
		System.out.printf("La suma del %d y %d es %d\n", numero1,numero2, suma);
		
		scanner.close();
		
	}
	
}
