package com.java.dsa.ifelse.String;

import java.util.Scanner;

public class StringBuffers {

    public static void main(String[] args) {
     

 
        
        Scanner sc=new Scanner(System.in);
        String A=sc.next();
        String B=sc.next();
        /* Enter your code here. Print output to STDOUT. */
        int sum= A.length()+B.length();
        System.out.println(sum);
        if(A.compareTo(B)>0){
            System.out.println("Yes");
        }
        else{
            System.out.println("No");
        }
        String n= A.concat(B);
        System.out.println(n);
        // Capitalize first character of each string and print them separated by a space
        A = A.substring(0,1).toUpperCase() + A.substring(1);
        B = B.substring(0,1).toUpperCase() + B.substring(1);
        System.out.println(A + " " + B);
    }
}
}
