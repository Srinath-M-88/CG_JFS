package com.java.oops.polymorphism;

public class Abstract_Main {
    public static void main(String[] args) {
        AbstractDemo_Subclass s1= new AbstractDemo_Subclass();
        s1.display();
        s1.addition();
        AbstractDemo ab1;//abstract class reference ab1=null 
        AbstractDemo ab2= new AbstractDemo_Subclass();
        // assigning a sub class object to super class reerence variable
        ab2.display();
        ab2.addition();
        // ab2.show();
    }
    
}
