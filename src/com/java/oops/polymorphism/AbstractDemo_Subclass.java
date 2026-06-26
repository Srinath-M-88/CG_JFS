package com.java.oops.polymorphism;

public class AbstractDemo_Subclass extends AbstractDemo{
    AbstractDemo_Subclass(){
        System.out.println("This is aSub Class Constructor");
    }
    @Override
    void addition(){
        int res=num1+num2;
        System.out.println(res);
    }

}
