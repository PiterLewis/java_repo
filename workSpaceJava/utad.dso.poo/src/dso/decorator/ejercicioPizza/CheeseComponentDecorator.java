package dso.decorator.ejercicioPizza;

public class CheeseComponentDecorator extends AbstractToppingComponentDecorator{
	public static final Double DEFAUL_PRICE = 2.25;
	public static final String DEFAULT_NAME = "Queso";
	//solo constructores, lo demás es parte de la clase abstracta
	
	public CheeseComponentDecorator(PizzaComponent pizzaComponent) {
		this(CheeseComponentDecorator.DEFAUL_PRICE,
				pizzaComponent);
	}
	
	public CheeseComponentDecorator(Double price, PizzaComponent pizzaComponent) {
		super(CheeseComponentDecorator.DEFAULT_NAME,
				price,
				pizzaComponent);
	}

	
}
