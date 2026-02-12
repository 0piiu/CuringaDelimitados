package entities;

public class Circle implements Shape {
	
	private double radius;
	
	public Circle() {
		
	}
	
	public Circle(double radius) {
		
	}
	
	public void setRadius(double radius) {
		this.radius = radius;
	}
	
	public double getRadius() {
		return radius; 
	}

	@Override
	public double area() {
		return Math.PI* Math.pow(radius, 2);
	}
	
}
