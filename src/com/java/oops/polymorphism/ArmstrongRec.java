package com.java.oops.polymorphism;

public class ArmstrongRec {

    public int arm(int n) {
        if (n == 0) {
            return 0;
        }

        int digit = n % 10;
        return digit * digit * digit + arm(n / 10);
    }

    public static void main(String[] args) {

        ArmstrongRec a1 = new ArmstrongRec();

        int num = 153;

        if (a1.arm(num) == num) {
            System.out.println(num + " is an Armstrong Number");
        } else {
            System.out.println(num + " is not an Armstrong Number");
        }
    }
}