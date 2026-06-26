package com.java.basics.controlStmts;

import java.util.Scanner;

public class PrimeInRange {
	y
	public static void main(String[] args) {

	 Scanner sc = new Scanner(System.in);
	 int start= sc.nextInt();
	 int end= sc.nextInt();
     int count;
     for(;start<=end;)//to check the range
    	 {
    	 count=0;
    	 for(int i=1;i<=start;i++) {
    		 if
    		 (start%i==0)
    		 {
    			 count++;
    		 }
    		  
    		 
    	 }
    	 if(count==2) {
    		 System.out.println("Prime No "+start);
    	 }
    	 start++;
     }
     

}
}
