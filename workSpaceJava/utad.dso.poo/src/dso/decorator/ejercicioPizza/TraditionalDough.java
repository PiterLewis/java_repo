package dso.decorator.ejercicioPizza;


public class TraditionalDough implements PizzaBaseComponent{
	
	public static final Double DEFAULT_PRICE = 8.0;
	public static final String DEFAULT_NAME = "Napolitana";
	private Double unitPrice;
	private String name;
	private DoughType doughType;
	
	public TraditionalDough() {
		this(TraditionalDough.DEFAULT_NAME);
	}
	
	
	public TraditionalDough(String name) {
		this(name, TraditionalDough.DEFAULT_PRICE);
	}

	public TraditionalDough(String name, Double basePrice) {
		this(name, basePrice, DoughType.GRUESA);
	}
	
	public TraditionalDough(String name, Double unitPrice, DoughType doughType) {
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
	
	public void setName(Double unitPrice) {
		this.unitPrice = unitPrice;
	}
	
	@Override
	public String getDescription() {
		return(this.name + " " + this.doughType + " " + this.unitPrice);
	}

	@Override
	public Integer toppingsNumber() {
		return 0;
	}


	
	public void setPizzaDough(DoughType doughType) {
		this.doughType = doughType;
	}


	public void setUnitPrice(Double unitPrice) {
		this.unitPrice = unitPrice;
	}
	
	public Double getUnitPrice() {
		return this.unitPrice;
	}
	public Double getPrice() {
		return this.unitPrice;
	}

	public String toString() {
		return "TraditionalDough [description =" +
				this.getDescription() + "]";
	}

	
}
