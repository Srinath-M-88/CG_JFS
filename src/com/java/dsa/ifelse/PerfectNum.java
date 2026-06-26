package com.java.dsa.ifelse;

public class PerfectNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=6;
		int fact=1;
		int sum=0;
		for(int i=1;i<=a/2;i++) {
			if(a%i==0) {
				sum=sum+i;
			}
		}
		if(sum==a) {
			System.out.println("Perfect num");
		}
		else {
			System.out.println("not");
		}
	}

}
