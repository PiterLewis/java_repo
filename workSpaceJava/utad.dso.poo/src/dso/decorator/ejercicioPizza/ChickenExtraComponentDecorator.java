package dso.decorator.ejercicioPizza;

public class ChickenExtraComponentDecorator extends AbstractToppingComponentDecorator{
	public static final Double DEFAUL_PRICE = 2.75 * 0.50;
	public static final String DEFAULT_NAME = "Extra Pollo";
	//solo constructores, lo demás es parte de la clase abstracta
	
	public ChickenExtraComponentDecorator(PizzaComponent pizzaComponent) {
		this(ChickenExtraComponentDecorator.DEFAUL_PRICE, pizzaComponent);
	}
	
	public ChickenExtraComponentDecorator(Double price, PizzaComponent pizzaComponent) {
		super(ChickenExtraComponentDecorator.DEFAULT_NAME, price, pizzaComponent);
	}
	
}
