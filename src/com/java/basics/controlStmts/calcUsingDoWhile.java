package com.java.basics.controlStmts;

import java.util.Scanner;

public class calcUsingDoWhile {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        char option;

        do {
            System.out.println("Enter number 1:");
            int a = sc.nextInt();

            System.out.println("Enter number 2:");
            int b = sc.nextInt();

            System.out.println("Enter operation (+, -, *, /, %):");
            char ch = sc.next().charAt(0);

            int result;

            switch (ch) {
                case '+':
                    result = a + b;
                    System.out.println("The value is: " + result);
                    break;

                case '-':
                    result = a - b;
                    System.out.println("The value is: " + result);
                    break;

                case '*':
                    result = a * b;
                    System.out.println("The value is: " + result);
                    break;

                case '/':
                    if (b != 0) {
                        result = a / b;
                        System.out.println("The value is: " + result);
                    } else {
                        System.out.println("Division by zero is not allowed.");
                    }
                    break;

                case '%':
                    if (b != 0) {
                        result = a % b;
                        System.out.println("The value is: " + result);
                    } else {
                        System.out.println("Modulo by zero is not allowed.");
                    }
                    break;

                default:
                    System.out.println("Invalid operation.");
            }

            System.out.println("Do you want to perform another operation? (Y/N)");
            option = sc.next().charAt(0);

        } while (option == 'Y' || option == 'y');

        sc.close();
        System.out.println("Calculator closed.");
    }
}