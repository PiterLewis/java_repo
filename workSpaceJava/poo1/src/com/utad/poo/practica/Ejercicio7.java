package com.utad.poo.practica;

import java.util.Scanner;

public class Ejercicio7 {

    
    public static double espacio(double num, double vel, double espInicial) {
        return espInicial + vel * num;  
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        double vel = 3.2;
        double espInicial = 5.5;
        
        
        System.out.print("Introduce los segundos que lleva el objeto en movimiento: "); 
        
        double num = scanner.nextDouble();
        double resultado = espacio(num, vel, espInicial);
       
       
        
        System.out.printf("El resultado es: %.2f metros\n", resultado);
        scanner.close();
    }
}
