package com.HandsOnAppln;
import java.util.*;

class Students{
	static int total=0;
	final int max=500;
	int stdId;
	void enroolStudents(int id) {
		if(total>=max) {
			System.out.println("Cannot enrool students");
			return;
		}
		stdId=id;
		total++;
	}
	void getTotalStudents() {
		System.out.println("Total : "+total);
	}
}
public class H5Student {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Students s=new Students();
		s.enroolStudents(101);
		s.enroolStudents(102);
		s.getTotalStudents();
	}
}
