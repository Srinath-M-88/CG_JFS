package com.java.ExceptionHandling;

import java.util.Scanner;

public class FinallyDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {

            int a = scanner.nextInt();
            int b = scanner.nextInt();
            int res = a / b;
            System.out.println(res);
        } catch (Exception e) {
            System.out.println("Exception raises");
        } finally {
            System.out.println("Statement from Finally Block");
        }
    }
}
