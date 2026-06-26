package com.java.oops.basics;

public class StaticV_Main {

	public static void main(String[] args) {
		StaticV.empDept="HR";
		// TODO Auto-generated method stub
		StaticV e1= new StaticV();
		e1.display();
		StaticV e2=new StaticV(12,"sai");
		e2.display();
		StaticV.result();
	}

}
