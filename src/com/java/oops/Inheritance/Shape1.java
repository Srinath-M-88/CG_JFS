package com.java.oops.Inheritance;

public abstract class Shape1 {
     
	protected int len,bre;
	Shape1(){
		len = 5;
		bre = 7;
        System.out.println("This is Abstract super class constructor");
	}
	
	abstract void  area();
	abstract void perimeter();
	
}