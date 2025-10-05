package dso.decorator.ejercicioPizza;

public class MeatComponentDecorator extends AbstractToppingComponentDecorator{
	public static final Double DEFAUL_PRICE = 4.25;
	public static final String DEFAULT_NAME = "Carne";
	//solo constructores, lo demás es parte de la clase abstracta
	
	public MeatComponentDecorator(PizzaComponent pizzaComponent) {
		this(MeatComponentDecorator.DEFAUL_PRICE,
				pizzaComponent);
	}
	
	public MeatComponentDecorator(Double price, PizzaComponent pizzaComponent) {
		super(MeatComponentDecorator.DEFAULT_NAME,
				price,
				pizzaComponent);
	}
	
}
