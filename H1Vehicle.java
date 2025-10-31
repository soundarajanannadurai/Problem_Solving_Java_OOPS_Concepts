package com.HandeOnallpn;

class vehicle{
	String brand;
	int year;
	void setInfo(String brand,int year) {
		this.brand=brand;
		this.year=year;
	}
	void displayInfo() {
		System.out.println("Brand: "+brand);
		System.out.println("Year: "+year);
	}
}

class car extends vehicle{
	String model;
	void setCarInfo(String brand,int year,String model) {
		setInfo(brand,year);
		this.model=model;
	}
	void display() {
		displayInfo();
		System.out.println("Model: "+model);
	}
}
public class H1Vehicle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		car c=new car();
		c.setCarInfo("BMW", 2025, "asdfg");
		c.display();
	}

}
