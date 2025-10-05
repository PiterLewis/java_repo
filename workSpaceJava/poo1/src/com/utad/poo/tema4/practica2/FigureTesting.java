package com.utad.poo.tema4.practica2;

import java.util.ArrayList;
import java.util.List;

public class FigureTesting {
    public static void main(String[] args) {
        // Crear una lista de figuras
        List<Figure> figuras = new ArrayList<>();

        // Crear instancias de Rectangle y Square
        Figure rectangulo = new Rectangulo("R-4", 5, 3);
        Figure cuadrado = new Cuadrado("C-5", 4);

        // Agregar las figuras a la lista
        figuras.add(rectangulo);
        figuras.add(cuadrado);

        // Mostrar información de cada figura
        for (Figure figura : figuras) {
            figura.drawTxt();
            figura.printDescription();

            // Usar instanceof para determinar el tipo de figura
            if (figura instanceof Cuadrado) {
                Cuadrado cu = (Cuadrado) figura;
                System.out.println("Este es un cuadrado con lado: " + cu.getBase());
            } else if (figura instanceof Rectangulo) {
                Rectangulo rect = (Rectangulo) figura;
                System.out.println("Este es un rectángulo con base: " + rect.getBase() + " y altura: " + rect.getAltura());
            }
            System.out.println();
        }
    }
}
