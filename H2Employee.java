package com.HandeOnallpn;

abstract class Employee {
    protected int employeeID;
    protected String name;
    public void setInfo(int employeeID,String name) {
        this.employeeID=employeeID;
        this.name=name;
    }
    public void displayInfo() {
        System.out.println("ID: "+employeeID);
        System.out.println("Name: "+name);
    }
    public abstract double calculateSalary();
}

class FullTimeEmployee extends Employee {
    private double salary;
    public void setFullTimeInfo(int employeeID,String name,double salary) {
        setInfo(employeeID,name);
        this.salary=salary;
    }
    public double calculateSalary() {
        return salary;
    }
}

class PartTimeEmployee extends Employee {
    private double hourlyRate;
    private int hoursWorked;
    public void setPartTimeInfo(int employeeID,String name,double hourlyRate,int hoursWorked) {
        setInfo(employeeID,name);
        this.hourlyRate=hourlyRate;
        this.hoursWorked=hoursWorked;
    }
    public double calculateSalary() {
        return hourlyRate*hoursWorked;
    }
}

class ContractEmployee extends Employee {
    private double monthlyPayment;
    private int contractDuration;
    public void setContractInfo(int employeeID,String name,double mp,int cd) {
        setInfo(employeeID,name);
        this.monthlyPayment=mp;
        this.contractDuration=cd;
    }
    public double calculateSalary() {
        return monthlyPayment*contractDuration;
    }
}
public class H2Employee {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FullTimeEmployee ftEmp=new FullTimeEmployee();
        ftEmp.setFullTimeInfo(1,"Soundar",50000);
        ftEmp.displayInfo();
        System.out.println("Salary: "+ftEmp.calculateSalary());
        PartTimeEmployee ptEmp=new PartTimeEmployee();
        ptEmp.setPartTimeInfo(2,"Tamil",20,25);
        ptEmp.displayInfo();
        System.out.println("Salary: "+ptEmp.calculateSalary());
        ContractEmployee ctEmp=new ContractEmployee();
        ctEmp.setContractInfo(3,"Rajan",15000,6);
        ctEmp.displayInfo();
        System.out.println("Salary: "+ctEmp.calculateSalary());
	}

}
