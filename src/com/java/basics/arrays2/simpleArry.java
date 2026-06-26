package com.java.basics.arrays2;
import java.util.Scanner;
public class simpleArry {

	public static void main(String[] args) {
		 int i;
		 int [] a=  new int[10];
		Scanner sc= new Scanner(System.in);
		for(i=0;i<20;i++) {
			a[i]=sc.nextInt();
			
		}
		// TODO Auto-generated method stub
		
		for( i=a.length-1;i>=0;i--) {
			System.out.print(a[i]+" ");
		}
		System.out.println();
	
	for(int j:a) {
		System.out.print(j+" ");
	}
	}
}
