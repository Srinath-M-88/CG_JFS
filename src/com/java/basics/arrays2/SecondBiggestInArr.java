package com.java.basics.arrays2;
import java.util.Scanner;

public class SecondBiggestInArr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] a = {3, 54, 65, 45, 33};

		int temp = 0;
		int big = 0;

		for (int i = 0; i < a.length; i++) {
		    if (a[i] > big) {
		        temp = big;
		        big = a[i];
		    }
		    else if(a[i]>temp&&a[i]!=big){
		    	temp=a[i];
		    	
		    }
		}

		System.out.println(temp);
		
		
	}
}