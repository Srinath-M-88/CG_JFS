package com.java.oops.basics;

public class ConstructorsDemo_Main {

	public static void main(String[] args) {
	//	ConstructortsDemo c1= new ConstructortsDemo();
	//	c1.displayValuse();
		//c1.ConstructortsDemo(4, 6);
		
		//c1.displayValue();
 
		ConstructortsDemo c2= new ConstructortsDemo(10,23);
		c2.displayValuse();
		ConstructortsDemo c3= new ConstructortsDemo(c2);
		ConstructortsDemo sysdemo3;//refeernce variable of a constructor class
		
		sysdemo3= new ConstructortsDemo(10,20);// assigining oject to a reerence varuable
		sysdemo3.displayValuse();// call the method with reference variable
		
	}

}
