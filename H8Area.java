package com.HandeOnallpn;

class area{
	static int CalculateArea(int len,int bre) {
		return len*bre;
	}
	static double CalculateArea(int radius) {
		return 3.14*radius*radius;
	}
	static double CalculateArea(double base,double height) {
		return 0.5*base*height;
	}
}
public class H8Area {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Area of rectangle: "+area.CalculateArea(5, 9));
		System.out.println("Area of circle: "+area.CalculateArea(3));
		System.out.println("Area of triangle: "+area.CalculateArea(4, 6));
	}

}
