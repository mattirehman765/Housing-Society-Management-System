public class Plot{

	private String ID;
	PlotType plottype;
	ShapeType shapetype;
	double area;
	private boolean isAvailable;
	
	//For Rectangles
	private int width;
	private int height;
	
	//For Trapezoids
	private int front;
	private int back;
	private int depth;

	
	int rows;
	int cols;
	//constructor for simple without area
	Plot(int rows, int cols, PlotType plottype, ShapeType shapetype, boolean isAvailable){
		ID = String.format("%d-%03d", rows, cols);
		this.plottype = plottype;
		this.shapetype = shapetype;
		this.isAvailable = isAvailable;
		this.rows = rows;
		this.cols = cols;
	}
	
	//Constructor For Rectangle Plots
	Plot(int width, int height, int rows, int cols, PlotType plottype, ShapeType shapetype, boolean isAvailable){
		ID = String.format("%d-%03d", rows, cols);
		this.plottype = plottype;
		this.shapetype = shapetype;
		this.isAvailable = isAvailable;
		this.rows = rows;
		this.cols = cols;
		this.width = width;
		this.height = height;
		
	}
	
	//Constructor For Trapezoid Plots
	Plot(int front, int back, int depth, int rows, int cols, PlotType plottype, ShapeType shapetype, boolean isAvailable){
		ID = String.format("%d-%03d", rows, cols);
		this.plottype = plottype;
		this.shapetype = shapetype;
		this.isAvailable = isAvailable;
		this.rows = rows;
		this.cols = cols;
		this.front = front;
		this.back = back;
		this.depth = depth;
	}

	public boolean booking(){
		if(this.isAvailable){
			this.isAvailable = false;
			return true;
		} else{
			return false;
		}
	}
	
	public boolean cancelling(){
		if(!this.isAvailable){
			this.isAvailable = true;
			return true;
		} else{
			return false;
		}
	}
	
	public double getArea(){
		if(this.shapetype == ShapeType.RECTANGLE){
			return width*height;
		} else if(this.shapetype ==ShapeType.TRAPEZOID){
			return ((front+back) /2)*depth;
		}
		return 0;
	}
	
	public String getId(){
		return ID;
	}
	public int getRows(){
		return rows;
	}
	public int getCols(){
		return cols;
	}	
	
	public boolean getIsavailable(){
		return isAvailable;
	}
	
	public PlotType getType(){
		return this.plottype;
	}

	@Override
	public String toString(){
		return String.format("[%s-Area:%.2f-%s-%s-%s]", ID, getArea(), plottype, shapetype, isAvailable?"A":"X");
	}

}