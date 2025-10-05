package dso.decorator.ejercicioPizza;

public class ChickenComponentDecorator extends AbstractToppingComponentDecorator{
	public static final Double DEFAUL_PRICE = 2.75;
	public static final String DEFAULT_NAME = "Pollo";
	//solo constructores, lo demás es parte de la clase abstracta
	
	public ChickenComponentDecorator(PizzaComponent pizzaComponent) {
		this(ChickenComponentDecorator.DEFAUL_PRICE,
				pizzaComponent);
	}
	
	public ChickenComponentDecorator(Double price, PizzaComponent pizzaComponent) {
		super(ChickenComponentDecorator.DEFAULT_NAME,
				price,
				pizzaComponent);
	}

	@Override
	public void setPizzaComponent(PizzaComponent pizzaComponent) {
		// TODO Auto-generated method stub
		
	}
	
}
