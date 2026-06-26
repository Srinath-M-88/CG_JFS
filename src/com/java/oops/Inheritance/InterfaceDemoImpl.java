package com.java.oops.Inheritance;

public class InterfaceDemoImpl implements InterfaceDemo {
    InterfaceDemoImpl(){

    System.out.println("This is interface imp class constructor");
    }
    public void display(){
        System.out.println("The value of a: "+a);
        System.out.println("The value of b: "+b);
    }
    public void addition(){
        int res=a+b;
        System.out.println("The res value is "+res);
    }
    public static void main(String[] args) {
        InterfaceDemoImpl imp = new InterfaceDemoImpl();
        imp.addition();
        imp.display();

    }
}
