package com.java.dsa.collections;

interface Left {
   default void m1() {
      System.out.println("Left default");
   }
}
interface Right{
    default void m1(){
        System.out.println("Right");
    }
}

public class DefaultInterface implements Right,Left {
    public void m1(){
        System.out.println("Overridedn");
        Left.super.m1();
        Right.super.m1();
    }
    public static void main(String[] args) {
        DefaultInterface d= new DefaultInterface();
        d.m1();
    }

    
}
