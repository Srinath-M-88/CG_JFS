package com.java.oops.Inheritance;

public class Rectangle1 extends Shape{
//	int len, bre;
	public Rectangle1() {
//		len=10;
//		bre=20;
		System.out.println("This is rectangle class");
	}
	void area() {
		int ar= len*bre;
		System.out.println("The rectangle area is "+ar);
	}

}
