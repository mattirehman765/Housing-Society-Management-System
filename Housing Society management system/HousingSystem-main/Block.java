public class Block{
	Plot plots[][] = new Plot[5][];
	String name;
	PlotType type;
	ShapeType shape;
	
	Park parks[] = new Park[5];
	ComercialMarket market;
	
	
	Block(String name){
		this.name = name;
		for(int i = 0; i < plots.length; i++){
			plots[i] = new Plot[10+i];
		}
		for(int i = 0; i < plots.length; i++){
			for(int j = 0; j < plots[i].length; j++){
				if(i == 0){
					type = PlotType.RES_5_MARLA;
					shape = ShapeType.RECTANGLE;
				} else if(i == 1){
					type = PlotType.RES_10_MARLA;
					shape = ShapeType.RECTANGLE;
				} else if(i == 2){
					type = PlotType.RES_1_KANAL;
					shape = ShapeType.TRAPEZOID;
				} else if(i == 3){
					type = PlotType.COMM_SHOP;
					shape = ShapeType.RECTANGLE;
				} else if(i == 4){
					type = PlotType.COMM_OFFICE;
					shape = ShapeType.RECTANGLE;
				}
				
				if(j == 4){
					type = PlotType.PARKING;
					shape = ShapeType.RECTANGLE;
				}
				
				//For Corner Plots of 1st 3 streets
				if(i < 2 && j == 3){
					plots[i][j] = new CornerPlot(23871, 3187632, 870, 980, i+1, j+1, type, shape, true);
				} else if(i == 2 && j == 3){
					plots[i][j] = new CornerPlot(43784, 4398, 54794, i+1, j+1, type, shape, true);
				} else if(i == 0){ //And now this for normal plots
					plots[i][j] = new Plot(4398754, 439287, i+1, j+1, type, shape, true);
				} else if(i == 1){
					plots[i][j] = new Plot(98231, 38217, i+1, j+1, type, shape, true);
				} else if(i == 2){
					plots[i][j] = new Plot(362871, 32632, 743943 ,i+1, j+1, type, shape, true);
				} else if(i == 3){
					plots[i][j] = new Plot(32871, 3261237, i+1, j+1, type, shape, true);
				} else if(i == 4){
					plots[i][j] = new Plot(398217, 439827, i+1, j+1, type, shape, true);
				}
			}
		}
		
		//For Parks
		for(int i = 0; i < parks.length; i++){
			parks[i] = new Park(ShapeType.RECTANGLE, 43, 50);
		}
		market = new ComercialMarket();
	}
	
	
	public void display(){
		for(int i = 0; i < plots.length; i++){
			for(int j = 0; j < plots[i].length; j++){
				System.out.println(plots[i][j]);
			}
		}
	}
	
	public boolean booking(int s, int p){
		if(plots[s][p].booking()){
			return true;
		} else{
			return false;
		}
	
	}
	
	public boolean cancelling(int s, int p){
		if(plots[s][p].cancelling()){
			return true;
		} else{
			return false;
		}
	}
	
	public String getName(){
		return name;
	}
	public String getName(int s, int p){
		return plots[s][p].getId();
		
	}
	
	//This Check Only For First Available Which Is Chained
	public String findFirstAvailable(){
		for(int i = 0; i < plots.length; i++){
			for(int j = 0; j < plots[i].length; j++){
				if(plots[i][j].getIsavailable()){
					return plots[i][j].getId();
				}
			}
			
		}
		return null;	
	}
	
	//And this For Finding First Corner Plot
	public String findFirstCornerPlot(){
		for(int i = 0; i < plots.length; i++){
			for(int j = 0; j < plots[i].length; j++){
				if(plots[i][j] instanceof CornerPlot && plots[i][j].getType() == PlotType.RES_1_KANAL){
					return plots[i][j].getId();
				}
			}
			
		}
		return null;	
	}

	//This is for finding first comm shop
	public String findFirstCommShop(){
		for(int i = 0; i < plots.length; i++){
			for(int j = 0; j < plots[i].length; j++){
				if(plots[i][j].getType() == PlotType.COMM_SHOP){
					return plots[i][j].getId();
				}
			}
		}
		return null;
	}
	
	@Override
	public String toString(){
		StringBuilder str = new StringBuilder();
		str.append(name + "\n");
		for(int i = 0; i < plots.length; i++){
			for(int j = 0; j < plots[i].length; j++){
				str.append(plots[i][j]+"\n");
			}
			str.append("\n");
		}
		str.append("===Ammenities===\n");
		for(int i = 0; i < parks.length; i++){
			str.append("\nPark"+(i+1)+": ");
			str.append(parks[i]);
		}
		str.append("\n\nCommercial Market:\n");
		
		
		str.append(market.toString()+"\n");
		return str.toString();
	}
}