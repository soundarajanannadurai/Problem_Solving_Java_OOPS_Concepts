package com.HandsOnAppln;
import java.util.*;

class Rectangle{
	int length,breadth;
	void setDim(int len,int bre) {
		length=len;
		breadth=bre;
	}
	int getArea() {
		return length*breadth;
	}
}
public class H2Rectangle {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int l,b;
		l=scan.nextInt();
		b=scan.nextInt();
		Rectangle rect=new Rectangle();
		rect.setDim(l, b);
		System.out.println(rect.getArea());
		scan.close();
	}
}
