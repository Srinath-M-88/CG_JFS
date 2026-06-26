package com.java.oops.polymorphism;

public abstract class AbstractDemo {
    protected int num1;
    protected int num2;
    AbstractDemo(){
        num1=100;
        num2=300;
        System.out.println("Statement from abstract class constructor");
    }
    void display(){
        System.out.println("The value of num1="+num1);
        System.out.println("The value of num2"+num2);
    }
    abstract void addition();
    
}
