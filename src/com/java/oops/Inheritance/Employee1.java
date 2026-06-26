package com.java.oops.Inheritance;

public class Employee1 {
    protected int empno;
    protected float basicsalary;
    

    Employee1() {
        empno = 155;
        basicsalary = 100000;
        System.err.println("Statement from Constructor");
    }

    void calculateSalary() {//over ridden method
        System.err.println("The salary is: " + basicsalary);
    }
}
