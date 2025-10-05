package dso.decorator.ejercicioPizza;

public abstract class AbstractToppingComponentDecorator implements PizzaComponentDecorator{
	
	protected PizzaComponent pizzaComponent;
	protected String name;
	protected Double unitPrice;
	
	public AbstractToppingComponentDecorator(String name,
				Double unitPrice, PizzaComponent pizzaComponent) {
		super();
		this.name = name;
		this.unitPrice = unitPrice;
		this.pizzaComponent = pizzaComponent;
	}
	
	public PizzaComponent getPizzaComponent() {
		return pizzaComponent;
	}
	
	public String getDescription() {
		return this.getPizzaComponent().getDescription() + 
				" con " + this.name + " ( " + this.unitPrice + " $ )";
	}

	public Double getPrice() {
		return this.getPizzaComponent().getPrice() + this.unitPrice;
	}

	public Double getUnitPrice() {
		return this.unitPrice;
	}
	
	public String getName(){
		return this.name;
	}
	
	public Integer toppingsNumber() {
		return this.getPizzaComponent().toppingsNumber() + 1;
	}
	
	@Override
	public void setPizzaComponent(PizzaComponent pizzaComponent) {
	    this.pizzaComponent = pizzaComponent;
	}

}

