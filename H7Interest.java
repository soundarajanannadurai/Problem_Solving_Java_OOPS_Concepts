package com.SelfStudyappln;

class InterestCalculator{
	public static double compoundInterest(double principal,double rate,int years) {
		return principal*Math.pow(1+rate/100, years);
	}
	public static double interestOnly(double principal,double rate,int years) {
		double total=compoundInterest(principal,rate,years);
		return total-principal;
	}
}
public class H7Interest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double p=10000,rate=5.0;
		int year=3;
		double t=InterestCalculator.compoundInterest(p, rate, year);
		double t1=InterestCalculator.compoundInterest(p, rate, year);
		System.out.println("Total Amount: "+t);
		System.out.println("Interest only: "+t1);
	}

}
