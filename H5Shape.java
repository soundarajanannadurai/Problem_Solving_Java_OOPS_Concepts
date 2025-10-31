package com.HandeOnallpn;

interface IShape{
	double area();
	double perimeter();
}
class rectangle implements IShape{
	double len,bre;
	rectangle(double len,double bre){
		this.len=len;
		this.bre=bre;
	}
	public double area() {
		return len*bre;
	}
	public double perimeter() {
		return 2*(len+bre);
	}
}
class circle implements IShape{
	double radius;
	circle(double radius){
		this.radius=radius;
	}
	public double area() {
		return 3.14*radius*radius;
	}
	public double perimeter() {
		return 2*3.14*radius;
	}
}
public class H5Shape {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		rectangle rect=new rectangle(5,3);
		circle c=new circle(10);
		System.out.println("Rectangle area: "+rect.area());
		System.out.println("Rectangle perimeter: "+rect.perimeter());
		System.out.println("Circle area: "+c.area());
		System.out.println("Circle perimeter: "+c.perimeter());
	}

}
