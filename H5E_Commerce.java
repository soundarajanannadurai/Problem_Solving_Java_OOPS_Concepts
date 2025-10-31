package com.HandeOnallpn;

abstract class Product {
    String name;
    double price;
    Product(String name,double price) {
        this.name=name;
        this.price=price;
    }
    abstract void AddToCart();
    double GetDiscount() {
        return price;
    }
}

class Book extends Product {
    Book(String name,double price) {
        super(name,price);
    }
    void AddToCart() {
        System.out.println(name+" book added");
    }
    double GetDiscount() {
        return price*0.9; 
    }
}

class Electronics extends Product {
    Electronics(String name,double price) {
        super(name,price);
    }
    void AddToCart() {
        System.out.println(name+" added");
    }
    double GetDiscount() {
        return price*0.85; 
    }
}
public class H5E_Commerce {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Book b=new Book("Java",500);
        Electronics laptop=new Electronics("Laptop",35000);
        b.AddToCart();
        laptop.AddToCart();
        System.out.println("Discount:"+b.GetDiscount());
        System.out.println("Discount:"+laptop.GetDiscount());
	}

}
