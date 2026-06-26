package com.java.oops.polymorphism;

public class Factorial {

	
		public int fact(int n) {
			if (n!=1) {
				n=n*fact(n-1);
			}
			else {
				
				return 1;
			}
			return n;
		}
		
		public static void main(String[] args) {
			Factorial f1= new Factorial();
			
			System.out.println(f1.fact(5));
	}

}
