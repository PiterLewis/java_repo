package dso.decorator.ejercicioPizza;

import java.text.DecimalFormat;

public class DecoratorRemoveExtrapatternTest {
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

        PizzaComponentDecorator pizzaHamComponent = AbstractExtraToppingComponentDecorator.instanceComponentDecorator(mixPizza, new HamExtraComponentDecorator());
        if (pizzaHamComponent instanceof HamExtraComponentDecorator) {
            ((HamExtraComponentDecorator) pizzaHamComponent).addExtra();
            System.out.println("Precio con extra de jamón " + dformat.format(mixPizza.getPrice()));
            System.out.println("Producio con extra de jamón " + mixPizza.getDescription());
        }

        PizzaComponentDecorator componentHasBroccoli = AbstractExtraToppingComponentDecorator.instanceComponentDecorator(mixPizza, new BroccoliExtraComponentDecorator());
        if (componentHasBroccoli instanceof PizzaComponentDecorator) {
            System.out.println("Este componente tiene al Broccoli como componente decorado");
            System.out.println(componentHasBroccoli.getDescription());
            PizzaComponentDecorator broccoliDecorator = (PizzaComponentDecorator) componentHasBroccoli.getPizzaComponent();
            System.out.println("Quitamos el Broccoli");
            componentHasBroccoli.setPizzaComponent(broccoliDecorator.getPizzaComponent());
        }
        System.out.println("Producio final " + mixPizza.getDescription());
        System.out.println("Precio final " + dformat.format(mixPizza.getPrice()));
    }
}