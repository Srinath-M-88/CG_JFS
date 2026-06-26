package com.java.basics;
import java.util.*;

public class Ternary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc= new Scanner(System.in);
		int a = sc.nextInt();
		int b= sc.nextInt();
		int c= sc.nextInt();
		int d =(a<b&&a<c)?a:(b<a&&b<c)?b:(c<a&&c<b)?c:(a==b)?a:(b==c)?b:c;
		System.out.println("a value is "+a);
		System.out.println("b value is "+b);
		System.out.println("c value is "+c);
		System.out.println("smallest value is "+d);



		
	}

}
