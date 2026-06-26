package com.java.oops.Inheritance;

public class Inheritance {
	protected int len, bre;
	Inheritance(){//super class nono pararetersed consturctor
		len=199;
		bre=200;
		System.out.println("Statement from super class construnctor");
	}
	Inheritance(int l, int b){//super class  pararetersed consturctor
		len=l;
		bre=b;
		System.out.println("Statement from super class construnctor");
	}
	public void display() {
		System.out.println("The value of len is "+len);
		System.out.println("The value of bre is "+bre);
	}


}
