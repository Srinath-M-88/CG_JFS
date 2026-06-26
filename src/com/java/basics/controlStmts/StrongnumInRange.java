package com.java.basics.controlStmts;

import java.util.Scanner;

public class StrongnumInRange {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);
	        System.out.println("Enter a number: ");
	        int n=sc.nextInt();//assusme n as the starting number of the range
	        int end=sc.nextInt();
	         
	        for(;n<=end;) {
	        	
	        
	        int strong=n;
	        int temp,sum=0;
	        
	        
	        for(;n!=0;)
	        {
	        	temp=n%10;
	        	int product=1;
	        	for(int i=1;i<=temp;i++)
	        	{
	        		product*=i;
	        	}
	        	sum+=product;
	        	n/=10;
	        }
	        	if(strong==sum) {
	        		System.out.println("Strong num"+strong);
	        	}else {
	        		System.out.println("not");
	        	}
	        	n++;
	        	
	}
	        

}
