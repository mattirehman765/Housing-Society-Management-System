public class Demo{
	public static void main(String args[]){
		Block block = new Block("Block 1");
		//block.display();	
		ComercialMarket market = new ComercialMarket();
		//market.display();
		
		//System.out.println(market.toString());
		
		
		//System.out.println(block.toString());
		
		//HousingSociety society = new HousingSociety("Lda 1");
		//System.out.println(society);
		
		CityHousing c1 = new CityHousing();
		//System.out.println(c1);
		
		//c1.booking(1, 1, 1, 1);
		//c1.cancelling(1, 1, 1, 1);
		//c1.cancelling(1, 1, 1, 1);
		
		//System.out.println(c1.findFirstAvailable());
		
		//System.out.println("\n---Checking Method Of Finding First CornerPlot");
		//System.out.println(c1.findFirstCornerPlot("LDA 2"));
		
		//System.out.println("\n---Checking Method Of Finding First Shop");	
		//System.out.println(c1.findFirstCommShop("LDA 1"));
		
		//Checking The Manual Growth Logic And addSociety addBlock methods
		HousingSociety newSociety = new HousingSociety("Bahria Town");
		c1.addSociety(newSociety);
		//System.out.println(c1);
		newSociety.addBlock(new Block("----Block D----"));
		newSociety.addBlock(new Block("----Block E----")); 
		System.out.println(c1);

		
	
	
		
	}
	
}