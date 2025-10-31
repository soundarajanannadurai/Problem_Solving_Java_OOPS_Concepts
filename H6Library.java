package com.SelfStudyappln;

class library{
	static int total=0;
	final int max=1000;
	int id;
	void addBook(int id) {
		if(total<max) {
			this.id=id;
			total++;
		}
		else {
			System.out.println("Capacity full");
		}
	}
	void gettotal() {
		System.out.println("Total books: "+total);
	}
}
public class H6Library {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		library l=new library();
		l.addBook(45);
		l.addBook(123);
		l.gettotal();
	}

}
