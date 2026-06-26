package com.java.oops.basics;

public class Student {
	private int stId;
	public int getStId() {
		return stId;
	}
	public void setStId(int stId) {
		this.stId = stId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	private String name;
	static String stDept;
	static {
		stDept= "Science";
		
	}
	public void display() {
		System.out.println("The student is: "+stId);
		System.out.println("The student name is " +name);
		System.out.println("The student dept is "+stDept);
	}
	

}
