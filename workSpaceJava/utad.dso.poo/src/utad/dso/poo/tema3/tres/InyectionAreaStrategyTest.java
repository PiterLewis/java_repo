package utad.dso.poo.tema3.tres;

import java.util.ArrayList;
import java.util.List;

public class InyectionAreaStrategyTest {

    public static void main(String[] args) {
        // Creamos una lista para almacenar objetos que implementen GeometricArea
        List<GeometricArea> geometricAreaList = new ArrayList<>();

        // Llenamos la lista con 10 objetos: alternamos entre Cuadrado y un "Circulo" anónimo
        for (int i = 0; i < 10; i++) {
            // Usamos un criterio aleatorio para decidir qué figura crear
            if (Math.random() < 0.5) {
                // Creamos un cuadrado con lado aleatorio entre 1.0 y 20.0
                Double side = InyectionContextAreaStrategy.getRandomDoubleBetweenRange(1.0, 20.0);
                Cuadrado cuadrado = new Cuadrado(side);
                geometricAreaList.add(cuadrado);
            } else {
                // Creamos un círculo mediante una clase anónima que implementa GeometricArea
                Double radius = InyectionContextAreaStrategy.getRandomDoubleBetweenRange(1.0, 20.0);
                GeometricArea circulo = new GeometricArea() {
                    // Calculamos el área usando la estrategia para círculos
                    private final Double area = new ContextAreaStrategy(new CircleAreaStrategy()).calcularArea(radius);

                    @Override
                    public Double calcularArea(Double parametro) {
                        // Si se necesitara recalcular, se puede hacer de esta forma:
                        return new ContextAreaStrategy(new CircleAreaStrategy()).calcularArea(parametro);
                    }

                    @Override
                    public Double getArea() {
                        return area;
                    }

                    @Override
                    public String toString() {
                        return "Circulo [radius=" + radius + ", area=" + area + "]";
                    }
                };
                geometricAreaList.add(circulo);
            }
        }
        
        // Creamos el contexto de inyección pasando la lista creada.
        InyectionContextAreaStrategy inyectionContextStrategy = new InyectionContextAreaStrategy(geometricAreaList);
        
        // Imprimimos la lista original
        System.out.println("Lista original:");
        inyectionContextStrategy.print();
        
        // Ordenamos la lista en orden ascendente según el área y la mostramos
        inyectionContextStrategy.sort(new AscendingAreaComparator());
        System.out.println("\nLista ordenada ascendentemente:");
        inyectionContextStrategy.print();
        
        // Ordenamos la lista en orden descendente según el área y la mostramos
        inyectionContextStrategy.sort(new DescendingAreaComparator());
        System.out.println("\nLista ordenada descendentemente:");
        inyectionContextStrategy.print();
    }
}
