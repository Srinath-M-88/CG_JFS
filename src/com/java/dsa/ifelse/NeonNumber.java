package com.java.dsa.ifelse;

public class NeonNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a= 4;
		int squ=a*a;
		int sum=0;
		while(squ>0) {
			int temp = squ%10;
			sum=sum+temp;
			squ=squ/10;
		}
		if(sum==a) {
			System.out.println("Neon Number");
		}
		else {
			System.out.println("not");
		}

	}

}
