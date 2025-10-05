package dso.decorator.ejercicioPizza;

import java.text.DecimalFormat;

public class DecoratorExtraPatternTest {
    public static void main(String[] args) {
        DecimalFormat dformat = new DecimalFormat("#.##");
        PizzaComponent mixPizza = new RomanDough();
        mixPizza = new BroccoliExtraComponentDecorator(mixPizza);
        mixPizza = new HamExtraComponentDecorator(mixPizza);
        mixPizza = new RedOnionExtraComponentDecorator(mixPizza);
        System.out.println("Precio: " + dformat.format(mixPizza.getPrice()));
        System.out.println("Producio: " + mixPizza.getDescription());
        System.out.println("Ingredients, " + mixPizza.toppingsNumber());
        System.out.println("Se aplica un descuento del 5%");
        mixPizza = new DiscountExtraComponentDecorator(0.05, mixPizza);
        System.out.println("Producio final: " + mixPizza.getDescription());
        System.out.println("Precio: " + dformat.format(mixPizza.getPrice()));
        System.out.println("Ingredients, " + mixPizza.toppingsNumber());
    }
}