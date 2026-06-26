package com.java.dsa.ifelse;
import java.util.Scanner;

public class PrimeInRange {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int range = sc.nextInt();

        for (int i = 2; i < range; i++) {       // Bug fix 1: start from 2, not 1
            boolean isPrime = true;              // Bug fix 2: reset per number, not once outside

            for (int j = 2; j <= Math.sqrt(i); j++) {  // Bug fix 3: correct boundary
                if (i % j == 0) {
                    isPrime = false;
                    break;                       // Bug fix 4: stop checking once divisor found
                }
                // REMOVED the else isPrime=true — this was overwriting the false
            }

            if (isPrime) {
                System.out.println("Prime: " + i);
            }
        }

        sc.close();
    }
}