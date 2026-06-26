package com.java.oops.Inheritance;

public class Circle extends Shape{
//	int r;
	Circle(){
//		r=13;
		System.out.println("This is Circle class");
		
	}
	void area() {
		double ar= 3.14*r*r;
		System.out.println("The radius value is "+ar);
	}
}
