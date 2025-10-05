package dso.decorator.ejercicioPizza;

public class TomatoComponentDecorator extends AbstractToppingComponentDecorator{
	public static final Double DEFAUL_PRICE = 1.20;
	public static final String DEFAULT_NAME = "Tomate";
	//solo constructores, lo demás es parte de la clase abstracta
	
	public TomatoComponentDecorator(PizzaComponent pizzaComponent) {
		this(TomatoComponentDecorator.DEFAUL_PRICE,
				pizzaComponent);
	}
	
	public TomatoComponentDecorator(Double price, PizzaComponent pizzaComponent) {
		super(TomatoComponentDecorator.DEFAULT_NAME,
				price,
				pizzaComponent);
	}
}
