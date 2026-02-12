package application;

import java.util.ArrayList;
import java.util.List;

import entities.Circle;
import entities.Rectangle;
import entities.Shape;

public class Project{

	public static void main(String[] args) {	
		
		List<Shape> list = new ArrayList<>(); 	
		
		list.add(new Rectangle(3.0, 2.0));
		list.add(new Circle(2.0));
		
		System.out.println("Total Area: " + totalArea(list));
		
	}
			
	public static double totalArea(List<Shape>list) {	
		double sum = 0.0;
		for(Shape item: list) {
			sum += item.area();		
		}
		return sum;					
	}
	
}
