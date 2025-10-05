package com.utad.poo.tema2;

import java.util.Scanner;

public class SumaElementosArray {

    // Declaramos los atributos de la clase
    private static final int NUM_ELEMENTOS = 10;
    private int[] array;
    private int numElementos;
    private int sumaElementos;

    // Constructor por defecto que llama al constructor con parámetro
    public SumaElementosArray() {
        this(NUM_ELEMENTOS);  // Llama al constructor con parámetros
    }

    // Constructor que recibe el número de elementos
    public SumaElementosArray(int num) {
        this.array = new int[num];
        this.numElementos = num;
        this.rellenaArray();
        this.sumarElementos();
    }

    // Método para sumar los elementos del array
    public void sumarElementos() {
        this.sumaElementos = 0;
        for (int i = 0; i < this.numElementos; i++) {
            this.sumaElementos += this.array[i];
        }
    }

    // Método para rellenar el array con números introducidos por el usuario
    public void rellenaArray() {
        Scanner scanner = new Scanner(System.in);
        int i = 0;
        while (i < this.numElementos) {
            System.out.println("Introduce un número: ");
            this.array[i] = scanner.nextInt();
            i++;  // Incrementamos el índice para evitar bucle infinito
        }
        scanner.close();
    }

    // Getter para obtener la suma de los elementos
    public int getSumaElementos() {
        return this.sumaElementos;
    }

    // Método main para probar la clase
    public static void main(String[] args) {
        SumaElementosArray sumaArray = new SumaElementosArray();
        System.out.println("La suma de los elementos es: " + sumaArray.getSumaElementos());
    }
}