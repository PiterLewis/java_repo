package dso.decorator.ejercicioPizza;
public class RedOnionExtraComponentDecorator extends AbstractExtraToppingComponentDecorator {
    public static final Double DEFAULT_PRICE = 0.80;
    public static final String DEFAULT_NAME = "Red onions";

    public RedOnionExtraComponentDecorator(PizzaComponent pizzaComponent) {
        this(RedOnionExtraComponentDecorator.DEFAULT_PRICE, pizzaComponent);
    }

    public RedOnionExtraComponentDecorator(double price, PizzaComponent pizzaComponent) {
        super(RedOnionExtraComponentDecorator.DEFAULT_NAME, price, pizzaComponent);
    }
}