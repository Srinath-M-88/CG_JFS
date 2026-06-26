package com.java.oops.Inheritance;

public class Rectangle extends Inheritance {
	public Rectangle() {
		 
		len=20;
		bre=39;
		System.out.println("Statement from Sub class constructor");
 	}
	public Rectangle(int l, int b) {
super(3,4);
		len=l;
		bre=b;
		System.out.println("Statement from Sub class constructor");
	}
	void printValue() {
		System.out.println(this.hashCode());
		System.out.println(super.hashCode());
		System.out.println(this.getClass());
		System.out.println(super.getClass());b
	}
	void area() {// sub class method
		int res=len*bre;
		System.out.println("The res value is "+res);
	}
	public static void main(String[] args) {
		Rectangle r1= new Rectangle();//sub sub class object creation
		r1.area();// calling sub class method 
		
		r1.display();// calling super class method
//		 r1.printValue();
		 Rectangle r2= new Rectangle(4,5);
		 r2.printValue();
	}

}
