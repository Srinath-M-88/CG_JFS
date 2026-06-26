package com.java.dsa.ifelse.arraysdas;
class Employee{
	private int empid;
	private String empname;
	private double empsal;
	
	
	public Employee(int empid, String empname, double empsal) {
		this.empid=empid;
		this.empname=empname;
		this.empsal=empsal;
	}
	public void setSalary(double salary) {
		if(salary>0) {
			this.empsal=empsal;
		}
		else {
			System.out.println("Invalid salary");
		}
	}
}

public class MainDemo {
	

	public static void main(String[] args) {
 
	}

}
