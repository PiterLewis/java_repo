package dso.decorator.ejercicioPizza;

public class SpinachComponentDecorator extends AbstractToppingComponentDecorator{
	public static final Double DEFAUL_PRICE = 1.50;
	public static final String DEFAULT_NAME = "Espinacas";
	//solo constructores, lo demás es parte de la clase abstracta
	
	public SpinachComponentDecorator(PizzaComponent pizzaComponent) {
		this(SpinachComponentDecorator.DEFAUL_PRICE,
				pizzaComponent);
	}
	
	public SpinachComponentDecorator(Double price, PizzaComponent pizzaComponent) {
		super(SpinachComponentDecorator.DEFAULT_NAME,
				price,
				pizzaComponent);
	}
	
}
