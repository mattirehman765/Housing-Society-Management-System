public class ComercialMarket{

	Shop shops[] = new Shop[12];
	int shopCount = 0;
	
	ShapeType shape;
	PlotType type;
	ComercialMarket(){
		for(int i = 0; i < shops.length; i++){
			shops[i] = new Shop(i+1, PlotType.COMM_SHOP, ShapeType.RECTANGLE);
			shopCount++;
		}
	
	}
	
	public void display(){
		for(int i = 0; i < shops.length; i++){
			System.out.println(shops[i]);
		}
	}
	
	@Override
	public String toString(){
		StringBuilder str = new StringBuilder();
		str.append("Total Shops-> "+shopCount + "\n");
		for(int i = 0; i < shops.length; i++){
			str.append(shops[i]+" ");
		}
		return str.toString();
	}



}