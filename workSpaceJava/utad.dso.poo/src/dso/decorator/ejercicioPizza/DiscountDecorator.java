package dso.decorator.ejercicioPizza;

public class DiscountDecorator extends AbstractToppingComponentDecorator{

	private Double discount;
	
	public DiscountDecorator(Double discount, PizzaComponent pizzaComponent) {
		super(discount.toString(), 0.0, pizzaComponent);
		this.discount = discount;
	}
	
	public Double getDiscount() {
		return discount;
	}
	
	public void setDiscount() {
		this.discount = discount;
	}

	public Double getPrice() {
		return this.getPizzaComponent().getPrice() * (1 - discount);
	}
	
	public String getDescription() {
		return this.pizzaComponent.getDescription() + "discount " + this.discount + ")";
	}
	public Integer toppingsNumber() {
		return this.getPizzaComponent().toppingsNumber();
	}
}
