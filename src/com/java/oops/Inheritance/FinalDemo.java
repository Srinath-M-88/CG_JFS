package com.java.oops.Inheritance;

public class FinalDemo {
    final protected int a,b;
    FinalDemo(){
        a=100;
        b=200;
        System.out.println("Final Super Class Constructor");
    }
    void display(){
        System.out.println("The value of a is "+a);
        System.out.println("The value of b is "+b);

    }
     void addition(){
        System.out.println("This is the addition method");
    }
    // public static void main(String[] args) {
    //     FinalDemo f1= new FinalDemo();
    //     f1.display();
    //     f1.addition();
    // }
    
    
}
