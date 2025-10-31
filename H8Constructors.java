package com.HandsOnAppln;
import java.util.*;

class Student{
	int studentId,age;
	String name,grade;
	Student(){
		studentId=0;
		name="Unknown";
		age=0;
		grade="Unknown";
	}
	Student(int id,String name,int age,String grade){
		this.studentId=id;
		this.name=name;
		this.age=age;
		this.grade=grade;
	}
	void display(){
		System.out.println("Student id: "+studentId);
		System.out.println("Student name: "+name);
		System.out.println("Student age: "+age);
		System.out.println("Student's grade: "+grade);
	}
}
public class H8Constructors {
	public static void main(String[] args) {
		Student s=new Student();
		s.display();
		Student ss=new Student(101,"Soundar",20,"B");
		ss.display();
	}
}
