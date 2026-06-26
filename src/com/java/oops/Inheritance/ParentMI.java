package com.java.oops.Inheritance;

public class ParentMI extends GrandParentMI{

	int c, d;
	ParentMI(){
		c=100;
		d=200;
		System.out.println("Parent constructor");
	}
	void display() {
	super.display();
		System.out.println("C value is"+c);
		System.out.println("D value is "+d);
	}
}
