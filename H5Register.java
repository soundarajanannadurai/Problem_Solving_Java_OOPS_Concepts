package com.SelfStudyappln;

class register{
	private int cash;
	public register() {
		cash=100;
	}
	public register(int cash) {
		this.cash=cash;
	}
	public int getBal() {
		return cash;
	}
	public void acceptAmount(int amount) {
		cash+=amount;
		System.out.println("Amount added: "+amount);
	}
}
public class H5Register {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		register r=new register();
		System.out.println("Register 1 balance: "+r.getBal());
		r.acceptAmount(50);
		System.out.println("Register 1 balance: "+r.getBal());
		register reg=new register(500);
		System.out.println("Register 1 balance: "+reg.getBal());
		reg.acceptAmount(50);
		System.out.println("Register 1 balance: "+reg.getBal());
	}

}
