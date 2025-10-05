package dso.decorator.ejercicioPizza;

public class BroccoliComponentDecorator extends AbstractToppingComponentDecorator{
	public static final Double DEFAUL_PRICE = 1.25;
	public static final String DEFAULT_NAME = "Brocoli";
	//solo constructores, lo demás es parte de la clase abstracta
	
	public BroccoliComponentDecorator(PizzaComponent pizzaComponent) {
		this(BroccoliComponentDecorator.DEFAUL_PRICE,
				pizzaComponent);
	}
	
	public BroccoliComponentDecorator(Double price, PizzaComponent pizzaComponent) {
		super(BroccoliComponentDecorator.DEFAULT_NAME,
				price,
				pizzaComponent);
	}

	
}
