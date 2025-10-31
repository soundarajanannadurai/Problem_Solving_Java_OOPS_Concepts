package com.HandsOnAppln;

class temperature{
	double celcius;
	double fahrenhit;
	void getcelcius(double celcius) {
		this.celcius=celcius;
		System.out.println(9.0/5.0*celcius+32);
	}
	void setfah(double farenhit) {
		this.fahrenhit=farenhit;
		System.out.println(5.0/9.0*(fahrenhit-32));
	}
}
public class H6Convertot {
	public static void main(String[] args) {
		temperature t=new temperature();
		t.getcelcius(30);
		t.setfah(98);
	}
}
