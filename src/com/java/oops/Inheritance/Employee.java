package com.java.oops.Inheritance;

public class Employee {
	protected int empid, empsal;
	public Employee() {
		empid=43400;
		empsal=56000;
		System.out.println("Statement from ");
	
	}
	void display() {
		System.out.println("Employee id: "+empid);
		System.out.println("Employee sal: "+empsal);
	}

}
