package com.java.oops.Inheritance;

public class Square extends Shape{
//	int s;
	public Square() {
//		s=3;
		System.out.println("This is Square class");
	}
	void area() {
		int ar= s*s;
		System.out.println("The area of square is "+ar);
	}

}
