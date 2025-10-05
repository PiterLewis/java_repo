package dso.decorator.ejercicioPizza;

public interface PizzaComponentDecorator extends PizzaComponent {
	//to-do decorador tiene acceso al componente decorado
	public PizzaComponent getPizzaComponent();
	public void setPizzaComponent(PizzaComponent pizzaComponent);
}
