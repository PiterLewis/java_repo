package dso.decorator.ejercicioPizza;

public class BroccoliExtraComponentDecorator extends AbstractExtraToppingComponentDecorator {
    public static final Double DEFAULT_PRICE = 1.25;
    public static final String DEFAULT_NAME = "Broccoli";

    public BroccoliExtraComponentDecorator() {
        this(null);
    }

    public BroccoliExtraComponentDecorator(PizzaComponent pizzaComponent) {
        this(BroccoliExtraComponentDecorator.DEFAULT_PRICE, pizzaComponent);
    }

    public BroccoliExtraComponentDecorator(Double price, PizzaComponent pizzaComponent) {
        super(BroccoliExtraComponentDecorator.DEFAULT_NAME, price, pizzaComponent);
    }
}