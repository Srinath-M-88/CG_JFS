package com.java.oops.Inheritance;

public class FinalDemoSubclass extends FinalDemo {

    FinalDemoSubclass(){
        System.out.println("This is FinalSub Class Constructor");
      
    }
    void addition(){
        int res =a+b;
        System.out.println(res);
    }
    
    public static void main(String[] args) {
        FinalDemo f1= new FinalDemoSubclass();
       f1.display();
       f1.addition();
    }
    
}
