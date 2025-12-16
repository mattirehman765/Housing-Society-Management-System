public class Shop{
	private String ID;
	PlotType type;
	ShapeType shape;
	
	int rows;
	Shop(int rows, PlotType type, ShapeType shape){
		ID = String.format("%d-%03d", 1, rows);
		this.type = type;
		this.shape = shape;
	}
	
	public String getId(){
		return ID;
	}
	
	@Override
	public String toString(){
		return String.format("[%s-%s-%s]", ID, type, shape);
	}


}