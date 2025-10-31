package com.HandeOnallpn;

import java.util.Arrays;

class array{
	static int ProcessArray(int[] arr) {
		int len=arr.length,i,sum=0;
		for(i=0;i<len;i++) {
			sum+=arr[i];
		}
		return sum;
	}
	static int ProcessArray(int[] arr,boolean t) {
		Arrays.sort(arr);
		return arr[4];
	}
	static int ProcessArray(int[] arr,int n) {
		int sum=0;
		for(int i=0;i<n;i++) {
			sum+=arr[i];
		}
		return sum/n;
	}
}
public class H9Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {1,2,3,4,5};
		System.out.println(array.ProcessArray(arr));
		System.out.println(array.ProcessArray(arr,true));
		System.out.println(array.ProcessArray(arr,5));
	}

}
