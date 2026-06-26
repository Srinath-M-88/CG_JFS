package com.java.basics.controlStmts;
import java.util.*;


public class armstrong {
	 

		public static void main(String[] args) {
			// TODO Auto-generated method stub
			Scanner sc= new Scanner(System.in);
			int start = sc.nextInt();
			int end =sc.nextInt();
			int temp, sum;
			for(;start<=end;) {
				int  amstrong = start;
				sum=0;
				for(;start !=0;) {
					temp = start%10;
					sum= sum+temp*temp*temp;
					start=start/10;
			
				}[]
				start=amstrong;
				if(sum==amstrong) {
					System.out.println(amstrong);
				}
				start++;
			}
		}

	}