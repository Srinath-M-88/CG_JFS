package com.java.oops.basics;

public class ConstructortsDemo {
	private int num1;
	private int num2;
	
	private ConstructortsDemo(){// non parameterized constructor
		num1=100;
		num2=299;
		System.out.println("Statement from Non-parameterised Constructor");
	}
	//if we give return type it will be constructor
	//void ConstructortsDemo(int a, int b){// parameterized constructors 
//		num1=a;
//		num2=b;
//		System.out.println("Statement from parameterized Constructor");
	ConstructortsDemo(ConstructortsDemo c2){// copy constructor
		num1=c2.num1;
		num2=c2.num2;
		System.out.println("Statement from copy constructor");
	}
	ConstructortsDemo(int num1, int num2){// Parameterized constructors
		this();//calling private non parameterized constructor
		this.num1=num1;
		this.num2=num2;
		System.out.println("Statement from parameterised Constructor");
	}
	private void add() {
		int res= num1+num2;
		System.out.println(res);
	}
	void displayValuse() {
		this.add();
		System.out.println("The val of num1 is: "+num1);
		System.out.println("The val of num2 is: "+num2);
	}
}
