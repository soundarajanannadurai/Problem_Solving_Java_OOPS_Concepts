package com.HandeOnallpn;

abstract class Shape {
    abstract double calculateArea();
}

class Rectangle extends Shape {
    double width,height;
    Rectangle(double w,double h) { 
    	width=w; 
    	height=h; }
    double calculateArea() { 
    	return width*height; }
}

class Circle extends Shape {
    double radius;
    Circle(double r) { 
    	radius=r; 
    }
    double calculateArea() { 
    	return Math.PI*radius*radius; 
    }
}
public class H10Area {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Shape rect=new Rectangle(4, 5);
        Shape circle=new Circle(3);
        System.out.println("Rectangle Area: "+rect.calculateArea());
        System.out.println("Circle Area: "+circle.calculateArea());
	}

}
