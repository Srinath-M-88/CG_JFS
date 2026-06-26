package com.java.basics.controlStmts;
import java.util.Scanner;

public class Reverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int rev = 0;

        for (;n != 0;) {
            int temp = n % 10;//4
            rev = rev * 10 + temp;//
            n /= 10;
        }

        System.out.println("Reversed number: " + rev);
        sc.close();
    }
}
