package com.java.ExceptionHandling;

import java.util.*;

public class ExceptionDemo {

    public void SampleException() {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        try {
            int res = a / b;
            System.out.println("The value of res is " + res);
        } catch (Exception e) {
            // System.out.println("After rising exception");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {

        // try{

        ExceptionDemo exception = new ExceptionDemo();
        exception.SampleException();
        // }catch(Exception e){
        System.out.println("div by zero exp");
        // }

    }
}
