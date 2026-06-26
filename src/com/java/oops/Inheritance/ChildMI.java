package com.java.oops.Inheritance;

public class ChildMI extends ParentMI{
	int e,f;
	ChildMI(){
		e=10;
		f=20;
		System.out.println("From child class constructor");
	}
	void display() {
	super.display();
		System.out.println("The vlaue of e "+e);
		System.out.println("The vlaue of f "+f);

	}
	void sum() {
		int res= a+b+c+d+e+f;
		System.out.println("The sum is "+ res);
	}
}
