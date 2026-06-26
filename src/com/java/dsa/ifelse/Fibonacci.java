package com.java.dsa.ifelse;

public class Fibonacci {

	public static void main(String[] args) {
		int num=9;
		int first =0;
		int second=1;
		int sum=0;
	
		for(int i=1;i<=num;i++) {
			System.out.println(first+" ");
			sum=sum+i;
			first=second;
			second=sum;l
		}

	}

}
