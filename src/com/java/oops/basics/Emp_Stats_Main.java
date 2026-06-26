package com.java.oops.basics;

public class Emp_Stats_Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Emp_Stats e1= new Emp_Stats();
		e1.setEmp_id(2);
		e1.setEmpsal(40000);
		System.out.println(e1.getEmp_id());
		System.out.println(e1.getEmpsal());
		e1.display();
	}
	

}
