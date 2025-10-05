package dso.decorator.ejercicioPizza;

public class HamComponentDecorator extends AbstractToppingComponentDecorator{
	public static final Double DEFAUL_PRICE = 4.12;
	public static final String DEFAULT_NAME = "Jamón";
	//solo constructores, lo demás es parte de la clase abstracta
	
	public HamComponentDecorator(PizzaComponent pizzaComponent) {
		this(HamComponentDecorator.DEFAUL_PRICE,
				pizzaComponent);
	}
	
	public HamComponentDecorator(Double price, PizzaComponent pizzaComponent) {
		super(HamComponentDecorator.DEFAULT_NAME,
				price,
				pizzaComponent);
	}
	
}
