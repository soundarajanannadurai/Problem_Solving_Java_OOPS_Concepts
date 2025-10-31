package com.SelfStudyappln;

class Author{
	String name,email;
	void setName(String name) {
		this.name=name;
	}
	void getEmail(String email) {
		this.email=email;
	}
	void display() {
		System.out.println("Author name: "+name);
		System.out.println("Author email: "+email);
	}
}
class book{
	String name,author;
	int price,quality;
	public book(String name,String author,int price,int quality) {
		this.name=name;
		this.author=author;
		this.price=price;
		this.quality=quality;
	}
	void setPrice(int price) {
		this.price=price;
	}
	void setQuality(int quality) {
		this.quality=quality;
	}
	void display() {
		System.out.println("Book name: "+name);
		System.out.println("Author: "+author);
		System.out.println("Price: "+price);
		System.out.println("Quality: "+quality);
	}
}
public class H2Book {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Author a=new Author();
		a.setName("asdfghjk");
		a.getEmail("asdfg@gmail.com");
		a.display();
		book b=new book("sdfghj","sdfvgbh",23,345);
		b.display();
		b.setPrice(500);
		b.setQuality(1000);
		b.display();
	}

}
