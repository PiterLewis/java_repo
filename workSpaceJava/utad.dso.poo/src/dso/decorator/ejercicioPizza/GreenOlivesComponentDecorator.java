package dso.decorator.ejercicioPizza;

public class GreenOlivesComponentDecorator extends AbstractToppingComponentDecorator{
	public static final Double DEFAUL_PRICE = 3.40;
	public static final String DEFAULT_NAME = "Aceitunas";
	//solo constructores, lo demás es parte de la clase abstracta
	
	public GreenOlivesComponentDecorator(PizzaComponent pizzaComponent) {
		this(GreenOlivesComponentDecorator.DEFAUL_PRICE,
				pizzaComponent);
	}
	
	public GreenOlivesComponentDecorator(Double price, PizzaComponent pizzaComponent) {
		super(GreenOlivesComponentDecorator.DEFAULT_NAME,
				price,
				pizzaComponent);
	}
	
}
