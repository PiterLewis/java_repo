package com.utad.poo.practica;

import java.util.Scanner;
//programa para leer un numero por salida estandar
//multiplica su numero por 20 y divide por 10

public class Ejercicio2 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int numero1;
		int division1;
		int division2;
		
		System.out.println("Di un numero cualquiera");
		numero1 = scanner.nextInt();
		
		division1 = numero1*20;
		System.out.println(division1/10);
		

		division2 = numero1 + division1;
		System.out.println(division2/10);
		
		if(division2/10 % 2 == 0) {
			
		}else {
			System.out.println(division2/10 %2);
		}
		scanner.close();
	}
}
