package com.HandsOnAppln;
import java.util.*;

class Employee{
	int salary,hours;
	void getInfo(int s,int h){
		salary=s;
		hours=h;
	}
	void addSal() {
		if(salary<500) {
			salary+=10;
		}
	}
	void addWork() {
		if(hours>6) {
			salary+=5;
		}
	}
	void display() {
		System.out.println("Salary : "+salary);
	}
}
public class H4Employee {

	public static void main(String[] args) {
		Employee e=new Employee();
		e.getInfo(400,10);
		e.addSal();
		e.addWork();
		e.display();
	}

}
