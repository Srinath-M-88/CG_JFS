package com.java.oops.basics;

public class StaticV {
	private int empId;//instace variable
	
	private String empName;//Instance variable
	static String empDept;//static variable
	static {
		System.out.println("This is static block statemnet");
		empDept="TR";
	}
	
StaticV(){
	empId=1001;
	empName="Rahul";
	System.out.println("Statements from non parameterised Constructor");
}
StaticV(int Id, String name){
	empId=Id;
	empName= name;
	System.out.println("Staticments from parameterised constructor");
}
void display() {
	System.out.println("The Emp ID id"+empId);
	System.out.println("Tme Emp name "+empName);
	System.out.println(empDept);
	empDept="Software";
}
static void result() {
	System.out.println("Statement from static method");
//	System.out.println("The Emp ID id"+empId);
//	System.out.println("Tme Emp name "+empName);
	System.out.println(empDept);
}
}

