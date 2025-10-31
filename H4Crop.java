package com.SelfStudyappln;

class Crop{
	String vegetable;
	int qty;
	Crop(String vegetable,int qty){
		this.vegetable=vegetable;
		this.qty=qty;
	}
	void display() {
		System.out.println(vegetable+" :"+qty);
	}
}
public class H4Crop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Crop c=new Crop("carrot",15);
		Crop p=new Crop("potato",20);
		Crop b=new Crop("brinjal",50);
		c.display();
		p.display();
		b.display();
	}

}
