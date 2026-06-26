package com.java.oops.basics;

public class Emp_Stats {

	public int getEmp_id() {
		return emp_id;
	}
	public void setEmp_id(int emp_id) {
		this.emp_id = emp_id;
	}
	public int getEmpsal() {
		return empsal;
	}
	public void setEmpsal(int empsal) {d
	int empsal;
	public void display() {
		if(empsal>100000) {
			System.out.println("Manager");
		}
		else if(empsal<=100000&&empsal>=50000) {
			System.out.println("Team Leader");
		}
		else if(empsal<=50000&&empsal>=30000) {
			System.out.println("Supervisor");
		}
		else {
			System.out.println("Agent");
		}
	}
}
