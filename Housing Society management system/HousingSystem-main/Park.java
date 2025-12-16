public class Park{

	int height;
	int width;
	double area;
	ShapeType shape;
	Park(ShapeType shape, int height, int width){
		this.height = height;
		this.width = width;
		this.shape = shape;
		area = calculateArea();
	}
	
	public double calculateArea(){
		return height*width;
	}
	
	@Override
	public String toString(){
		return String.format("[%s-%dx%d-Area:%.2f]",shape,height,width, area);
	}
	


}