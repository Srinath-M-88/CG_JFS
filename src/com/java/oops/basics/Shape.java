package com.java.oops.basics;

public class Shape {

 private int len, bre;
 Shape(){// constructor
	 len=10;
	 bre=10;
	 System.out.println("From Shape Class Consturctor");
	 


	}
 void display() {
	 System.out.println("The value of len is "+len);
	 System.out.println("The value of bre is "+bre);
	 
 }

 void area() {
	 int res =len*bre;
	 System.out.println("The area of rectangle "+res);}
 int area(int side) {
	 int res=side*side;
	 return res;
	 
 }
 void area(float f1) {
	 float res = 3.14f*f1*f1;
	 System.out.println("The area of a circle is "+res);
	 
 }float area(int height, float base){
	 float res=0.5f*height*base;
	 return res;
 }
// public static void main(String[] args) {
//	Shape s1= new Shape();
//	s1.display();
//	s1.area();
//	s1.area(2);
//	s1.area(2.0f);
//	s1.area(2,5.0f);
//	
//}
}
