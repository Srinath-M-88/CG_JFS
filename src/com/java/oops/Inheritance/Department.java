package com.java.oops.Inheritance;

import com.java.basics.controlStmts.calcUsingDoWhile;

public class Department extends Employee{
	void position( ) {
		if(empsal>=50000) {
			System.out.println("Manager");
		}else if(empsal<50000&&empsal>=35000) {
			System.out.println("Team Leader");
		}
		else if(empsal<35000) {
			System.out.println("Agent");
		}

	}
 
}
