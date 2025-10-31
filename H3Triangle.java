package com.HandsOnAppln;
import java.util.*;

class Triangle{
	int a,b,c;
	Triangle(){
		a=3;
		b=4;
		c=5;
	}
	double getArea(){
		return (0.5*a*b);
	}
	int getPerimeter() {
		return (a+b+c);
	}
}
public class H3Triangle {

	public static void main(String[] args) {
		Triangle t=new Triangle();
		System.out.println("Area : "+t.getArea());
		System.out.println("Perimeter : "+t.getPerimeter());
	}
}
