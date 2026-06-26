package com.java.oops.polymorphism;

public class StrongRec {

    int sum = 0;

    public int fact(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }

        return n * fact(n - 1);
    }

    public int strong(int n) {
        if (n != 0) {

            int temp = n % 10;
            sum += fact(temp);

            strong(n / 10);
        }

        return sum;
    }

    public static void main(String[] args) {

        StrongRec s1 = new StrongRec();

        int num = 145;

        if (s1.strong(num) == num) {
            System.out.println(num + " is a Strong Number");
        } else {
            System.out.println(num + " is not a Strong Number");
        }
    }
}