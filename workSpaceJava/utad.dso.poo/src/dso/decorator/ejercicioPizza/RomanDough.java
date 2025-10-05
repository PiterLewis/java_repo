package dso.decorator.ejercicioPizza;

public class RomanDough implements PizzaBaseComponent{
	public static final Double DEFAULT_PRICE = 9.0;
	public static final String DEFAULT_NAME = "Romana";
	private Double unitPrice;
	private String name;
	private DoughType doughType;
	
	public RomanDough() {
		this(RomanDough.DEFAULT_NAME);
	}
	
	public RomanDough(String name) {
		this(name, RomanDough.DEFAULT_PRICE);
	}
	public RomanDough(String name, Double basePrice) {
		this(name, basePrice, DoughType.FINA);
	}

	public RomanDough(String name, Double unitPrice, DoughType doughType) {
		super();
		this.unitPrice = unitPrice;
		this.doughType = doughType;
		this.name = name;
	}
	
	public DoughType getDoughType() {
		return this.doughType;
	}
	
	public void setDoughType(DoughType doughType) {
		this.doughType = doughType;
	}
	
	public String getName() {
		return this.name;
	}
	
	public void setname(String name) {
		this.name = name;
	}
	public void setUnitPrice(Double unitPrice) {
		this.unitPrice = unitPrice;
	}
	
	@Override
	public Double getUnitPrice() {
		return this.unitPrice;
	}

	@Override
	public String getDescription() {
		return(this.name + " " + this.doughType + " " + this.unitPrice);
	}

	@Override
	public Double getPrice() {
		return this.unitPrice;
	}

	@Override
	public Integer toppingsNumber() {
		return 0;
	}
	
	public String toString() {
		return "TraditionalDough [ description = " +
				this.getDescription() + "]";
	}
	
	
}
