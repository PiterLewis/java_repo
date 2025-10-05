package dso.decorator.ejercicioPizza;

public class RedOnionsComponentDecorator extends AbstractToppingComponentDecorator{
	public static final Double DEFAUL_PRICE = 0.80;
	public static final String DEFAULT_NAME = "Cebolla Roja";
	//solo constructores, lo demás es parte de la clase abstracta
	
	public RedOnionsComponentDecorator(PizzaComponent pizzaComponent) {
		this(RedOnionsComponentDecorator.DEFAUL_PRICE,
				pizzaComponent);
	}
	
	public RedOnionsComponentDecorator(Double price, PizzaComponent pizzaComponent) {
		super(RedOnionsComponentDecorator.DEFAULT_NAME,
				price,
				pizzaComponent);
	}
	
}
