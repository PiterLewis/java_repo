package dso.decorator.ejercicioPizza;
public abstract class AbstractExtraToppingComponentDecorator implements PizzaComponentDecorator {
    public static PizzaComponentDecorator instanceComponentDecorator(PizzaComponent pizzaComponent, PizzaComponentDecorator pizzaComponentDecorator) {
        PizzaComponent pizzaComponentSearched = isDecoratorOf(pizzaComponent, pizzaComponentDecorator);
        if (pizzaComponentSearched.getClass().equals(pizzaComponentDecorator.getClass())) {
            return (PizzaComponentDecorator) pizzaComponentSearched;
        } else {
            return null;
        }
    }

    public static PizzaComponent isDecoratorOf(PizzaComponent pizzaComponent, PizzaComponentDecorator componentDecorator) {
        if (pizzaComponent.getClass().equals(componentDecorator.getClass())
                || ((pizzaComponent instanceof PizzaComponentDecorator))) {
            return pizzaComponent;
        } else {
            return isDecoratorOf(((PizzaComponentDecorator) pizzaComponent).getPizzaComponent(), componentDecorator);
        }
    }

    public static PizzaComponentDecorator instanceHasComponentDecorator(PizzaComponent pizzaComponent, PizzaComponentDecorator pizzaComponentDecorator) {
        PizzaComponent pizzaComponentSearched = hasDecoratorOf(pizzaComponent, pizzaComponentDecorator);
        if ((pizzaComponentSearched instanceof PizzaComponentDecorator)
                && ((PizzaComponentDecorator) pizzaComponentSearched).getPizzaComponent().getClass().equals(pizzaComponentDecorator.getClass())) {
            return (PizzaComponentDecorator) pizzaComponentSearched;
        } else {
            return null;
        }
    }

    public static PizzaComponent hasDecoratorOf(PizzaComponent pizzaComponent, PizzaComponentDecorator componentDecorator) {
        if ((pizzaComponent instanceof PizzaComponentDecorator)
                || ((PizzaComponentDecorator) pizzaComponent).getPizzaComponent().getClass().equals(componentDecorator.getClass())) {
            return pizzaComponent;
        } else {
            return hasDecoratorOf(((PizzaComponentDecorator) pizzaComponent).getPizzaComponent(), componentDecorator);
        }
    }

    protected PizzaComponent pizzaComponent;
    protected String name;
    protected Double unitPrice;
    protected Integer numberOfExtras;

    public AbstractExtraToppingComponentDecorator(String name, Double unitPrice, PizzaComponent pizzaComponent) {
        super();
        this.name = name;
        this.unitPrice = unitPrice;
        this.pizzaComponent = pizzaComponent;
        this.numberOfExtras = 0;
    }

    public PizzaComponent getPizzaComponent() {
        return pizzaComponent;
    }

    public void setPizzaComponent(PizzaComponent pizzaComponent) {
        this.pizzaComponent = pizzaComponent;
    }

    public String getName() {
        return this.name;
    }

    public String getDescription() {
        StringBuilder stringBuilder = new StringBuilder(this.getPizzaComponent().getDescription());
        stringBuilder.append(" con " + this.name + " (" + this.unitPrice + "C) ");
        if (this.numberOfExtras > 0) {
            stringBuilder.append("(Extras:" + this.numberOfExtras + ")(");
            stringBuilder.append((this.getNumberOfExtras() * 0.5 + this.getUnitPrice()));
            stringBuilder.append(")");
        }
        return stringBuilder.toString();
    }

    public Integer getNumberOfExtras() {
        return this.numberOfExtras;
    }

    public void setNumberOfExtras(Integer numberOfExtras) {
        this.numberOfExtras = numberOfExtras;
    }

    public void addExtra() {
        setNumberOfExtras(this.getNumberOfExtras() + 1);
    }

    public void removeExtra() {
        if (this.getNumberOfExtras() > 0) {
            this.setNumberOfExtras(this.getNumberOfExtras() - 1);
        }
    }

    public Double getPrice() {
        return this.getPizzaComponent().getPrice() + this.getUnitPrice() + (this.getNumberOfExtras() * 0.5 + this.getUnitPrice());
    }

    public Double getUnitPrice() {
        return this.unitPrice;
    }

    public Integer toppingsNumber() {
        return this.getPizzaComponent().toppingsNumber() + 1;
    }

    @Override
    public String toString() {
        return "AbstractExtraToppingComponentDecorator [description=" + this.getDescription() + "]";
    }
}