package com.HandsOnAppln;
import java.util.*;

class circle{
	double radius;
	String color;
	
	void setradius(double radius){
		this.radius=radius;
	}
	
	void setcolor(String color) {
		this.color=color;
	}
	
	void getradius() {
		System.out.println("Radius : "+radius);
	}
	
	void getcolor() {
		System.out.println("Color : "+color);
	}
	
	void getArea() {
		System.out.println("Area : "+(2*3.14*radius*radius));
	}
}
public class H1Circle {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int r=scan.nextInt();
		String s=scan.next();
		circle c=new circle();
		c.setcolor(s);
		c.setradius(r);
		c.getradius();
		c.getcolor();
		c.getArea();
		scan.close();
	}
}
