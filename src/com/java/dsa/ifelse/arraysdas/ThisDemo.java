package com.java.dsa.ifelse.arraysdas;

class This_Super {
	int sal=60000;
	public void getSal(int sal) {
		sal=50000;
		System.out.println("my parent salary :"+sal);
		
	}
}
public class ThisDemo extends This_Super{
	int sal=3000;
	public void getSal(int sal) {
		sal=20000;
		System.out.println("my sal is: "+sal);
		System.out.println("my global sal "+this.sal);
		super.getSal(40000);
		System.out.println("my parent globla salary : "+ super.sal);
		
	}

	public static void main(String[] args) {

		ThisDemo td= new ThisDemo();
		td.getSal(10000);
	}

}
