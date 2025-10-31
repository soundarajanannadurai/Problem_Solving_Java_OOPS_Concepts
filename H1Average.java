package com.SelfStudyappln;

class Average{
	int a,b,c;
	void getNumber(int a,int b,int c) {
		this.a=a;
		this.b=b;
		this.c=c;
	}
	void display() {
		System.out.println((a+b+c)/3);
	}
}
public class H1Average {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Average a=new Average();
		a.getNumber(5, 10, 15);
		a.display();
	}

}
