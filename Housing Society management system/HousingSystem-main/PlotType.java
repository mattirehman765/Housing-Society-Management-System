public enum PlotType{
	RES_5_MARLA("5 Marla", 4000000), RES_10_MARLA("10 Marla", 7500000), RES_1_KANAL("1 Kanal", 14000000), COMM_SHOP("Shop", 3000000), COMM_OFFICE("Office", 5000000), PARKING("Parking", 200000);
	
	private final String name;
	private double price;
	PlotType(String name, double price){
		this.name = name;
		this.price = price;
	}
	
	public String getName(){
		return name;
	}
	public void setPrice(double price){
		this.price = price;
		
	}
	public double getPrice(){
		return price;
	}
	@Override
	public String toString(){
		return String.format("PlotName:%s--Price: %.2f",name, price);
	}
}