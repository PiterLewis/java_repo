package dso.decorator.ejercicioPizza;

public class TomatoExtraComponentDecorator extends AbstractExtraToppingComponentDecorator {
    public static final Double DEFAULT_PRICE = 1.20;
    public static final String DEFAULT_NAME = "Tomate";

    public TomatoExtraComponentDecorator(PizzaComponent pizzaComponent) {
        this(TomatoExtraComponentDecorator.DEFAULT_PRICE, pizzaComponent);
    }

    public TomatoExtraComponentDecorator(Double price, PizzaComponent pizzaComponent) {
        super(TomatoExtraComponentDecorator.DEFAULT_NAME, price, pizzaComponent);
    }
}