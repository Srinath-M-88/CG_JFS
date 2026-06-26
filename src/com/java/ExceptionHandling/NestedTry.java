package com.java.ExceptionHandling;

import java.util.Scanner;

import com.java.basics.controlStmts.pat2;

public class NestedTry {
    public void displayException() {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        try {
            int res = a / b;// AE
            System.out.println("The res value" + res);
            try {
                int[] arr = { 1, 2, 3, 4, 5 };
                arr[10] = 100;// AIOBE
            } catch (Exception e) {
                System.out.println("From Inner catch" + e);
            }
        } catch (Exception e) {
            System.out.println("From outer catch" + e);
        }
    }

    public static void main(String[] args) {
        NestedTry n = new NestedTry();
        n.displayException();
    }

}
