package com.SelfStudyappln;
import java.util.*;

class TaxOnSalary{
	private double salary;
	private boolean pan;
	public TaxOnSalary(boolean pan) {
		this.pan=pan;
		this.salary=1000;
	}
	public TaxOnSalary() {
		this.salary=0;
		this.pan=false;
	}
	public void input(double salary) {
		this.salary=salary;
	}
	public double calculateTax() {
		if(salary<180000) {
			return pan?0:0.05*salary;
		}
		else if(salary<500000) {
			return 0.1*salary;
		}
		else if(salary<1000000) {
			return 0.2*salary;
		}
		else {
			return 0.3*salary;
		}
	}
}
public class H10testTax {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		TaxOnSalary tax1=new TaxOnSalary(true);
		double s1=scan.nextDouble();
		tax1.input(s1);
		System.out.println("Tax: "+tax1.calculateTax());
		TaxOnSalary tax2=new TaxOnSalary();
		double s2=scan.nextDouble();
		tax2.input(s2);
		System.out.println("Tax: "+tax2.calculateTax());
		scan.close();
	}

}
