package dso.decorator.ejercicioPizza;

public class HamExtraComponentDecorator extends AbstractExtraToppingComponentDecorator {
    public static final Double DEFAULT_PRICE = 4.12;
    public static final String DEFAULT_NAME = "Ham";

    public HamExtraComponentDecorator() {
        this(null);
    }

    public HamExtraComponentDecorator(PizzaComponent pizzaComponent) {
        this(HamExtraComponentDecorator.DEFAULT_PRICE, pizzaComponent);
    }

    public HamExtraComponentDecorator(double price, PizzaComponent pizzaComponent) {
        super(HamExtraComponentDecorator.DEFAULT_NAME, price, pizzaComponent);
    }
}