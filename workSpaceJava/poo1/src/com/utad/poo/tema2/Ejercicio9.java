package com.utad.poo.tema2;

import java.util.Scanner;

public class Ejercicio9 {
	//recursiva para calcular el factorial
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int numero;
		int factorial = 0;
		//int incremento = 0;
		
		System.out.printf("indica un numero\n");
		numero = scanner.nextInt();
		
		/*while(numero != -1) {
			incremento += factorial;
			factorial ++;
			numero--;
		}*/
		
		for(int i =0; i<=numero; i++) {
			factorial += i;
		}
				
		System.out.printf("El numero es: %d\n", factorial);
		//System.out.printf("el factorial es: %d\n", incremento);
		scanner.close();
	}
	
}
