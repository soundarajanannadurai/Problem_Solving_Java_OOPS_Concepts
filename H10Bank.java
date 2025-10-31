package com.HandsOnAppln;

class Bank{
	private int acNumber;
	private String name;
	private double acBalance;
	public void setacNumber(int acNumber) {
		if(acNumber>0) {
			this.acNumber=acNumber;
		}
	}
	public void setName(String name) {
		if(name!=null) {
			this.name=name;
		}
	}
	public void setBalance(double acBalance) {
		if(acBalance>=0) {
			this.acBalance=acBalance;
		}
	}
	public void deposit(double amount) {
		if(amount>0) {
			acBalance+=amount;
		}
	}
	public void withdraw(double amount) {
		if(amount>0&&amount<=acBalance) {
			acBalance-=amount;
		}
	}
	void display() {
		System.out.println("Account number: "+acNumber);
		System.out.println("Account name: "+name);
		System.out.println("Balance: "+acBalance);
	}
}
public class H10Bank {

	public static void main(String[] args) {
		Bank b=new Bank();
		b.setacNumber(1234);
		b.setName("soundar");
		b.setBalance(500);
		b.display();
		b.deposit(1000);
		b.withdraw(400);
		b.display();
	}

}
