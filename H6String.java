package com.HandeOnallpn;

public class H6String {
	static void ProcessString(String str) {
		System.out.println("Uppercase: "+str.toUpperCase());
	}
	static void ProcessString(String str,int len) {
		System.out.println("Length: "+str.length());
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="SoundarRajan";
		ProcessString(str);
		ProcessString(str,1);
	}

}
