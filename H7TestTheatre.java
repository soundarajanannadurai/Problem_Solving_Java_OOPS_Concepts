package com.HandsOnAppln;
import java.util.*;

class Theatre{
	int theatreId,totalScreens;
	String theatreName,theatreLocation;
	void setDetails(int id,String name,int screen,String location) {
		theatreId=id;
		theatreName=name;
		totalScreens=screen;
		theatreLocation=location;
	}
	void display() {
		System.out.println("Theatre id: "+theatreId);
		System.out.println("Theatre Name: "+theatreName);
		System.out.println("Total theatre screens: "+totalScreens);
		System.out.println("Theatre location: "+theatreLocation);
		System.out.println();
	}
}
public class H7TestTheatre {

	public static void main(String[] args) {
		Theatre t=new Theatre();
		t.setDetails(101, "ARRS", 5, "Salem");
		t.display();
		t.setDetails(202, "KVP", 3, "Elampallai");
		t.display();
	}
}
