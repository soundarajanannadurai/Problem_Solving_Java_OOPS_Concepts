package com.SelfStudyappln;

class product{
	int id,quantity,price;
	String name;
	product(){
		id=0;
		name="Unknown";
		price=0;
		quantity=0;
	}
	product(int id,String name,int price,int quantity){
		this.id=id;
		this.name=name;
		this.price=price;
		this.quantity=quantity;
	}
	void display() {
		System.out.println("Id: "+id);
		System.out.println("Name: "+name);
		System.out.println("Price: "+price);
		System.out.println("Quantity: "+quantity);
	}
}
public class H3Store {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		product p1=new product();
		product p=new product(1,"pen",10,100);
		p1.display();
		p.display();
	}

}
