package com.HandeOnallpn;

abstract class MenuItem {
    String name;
    double price;
    MenuItem(String name,double price) {
        this.name=name;
        this.price=price;
    }
    abstract void cook();
}
class Burger extends MenuItem {
    Burger(String name,double price) {
        super(name,price);
    }
    void cook() {
        System.out.println("Cooking: "+name);
    }
}
class Pizza extends MenuItem {
    Pizza(String name,double price) {
        super(name,price);
    }
    void cook() {
        System.out.println("Cooking: "+name);
    }
}
public class H3Restarunt {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Burger b = new Burger("Burger", 50);
        Pizza p = new Pizza("Pizza", 80);
        b.cook();
        p.cook();
	}

}
