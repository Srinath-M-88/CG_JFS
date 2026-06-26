package com.java.oops.Inheritance;

public class BMI implements Srinath,Ashraf {

    @Override
    public void display() {
        
         System.out.println("The h and w of srinath is "+weight);
         System.out.println("height is "+height);
    }

    @Override
    public void sum() {
        // TODO Auto-generated method stub
        float b=weight/(height*height);
        System.out.println("The bmi of srinath is "+b);
        
    }

    @Override
    public void displayA() {
        // TODO Auto-generated method stub
        System.out.println("The h and w of ashraf is "+weightA);
         System.out.println("height is "+heightA);
        
    }

    @Override
    public void sumA() {
        // TODO Auto-generated method stub
         float b=weight/(height*height);
        System.out.println("The bmi of Ashraf is "+b);
        
    }
    public static void main(String[] args) {
        BMI b1= new BMI();
        b1.display();
        b1.sum();
        b1.displayA();
        b1.sumA();
        
    }
}
