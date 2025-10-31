package com.HandsOnAppln;
import java.util.*;

class flight{
	private int flightnumber;
	private String destination;
	private float distance,fuel;
	private void callFuel() {
		if(distance<=1000) {
			fuel=500;
		}
		else if(distance<=2000) {
			fuel=1100;
		}
		else {
			fuel=2200;
		}
	}
	public void feedInfo() {
		Scanner scan=new Scanner(System.in);
		flightnumber=scan.nextInt();
		scan.nextLine();
		destination=scan.nextLine();
		distance=scan.nextFloat();
		callFuel();
	}
	public void show() {
		System.out.println("Flight Number: "+flightnumber);
        System.out.println("Destination: "+destination);
        System.out.println("Distance: "+distance);
        System.out.println("Fuel Required: "+fuel);
	}
}
public class H9Flight {

	public static void main(String[] args) {
		flight f=new flight();
		f.feedInfo();
		f.show();
	}

}
