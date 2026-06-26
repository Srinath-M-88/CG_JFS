package com.java.ExceptionHandling;

import java.util.Scanner;

public class NestedFinally {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        try{
            int a= sc.nextInt();
            int b= sc.nextInt();
            int res= a/b;
            try{
                int[] arr = { 1, 2, 3, 4, 5 };
                arr[10] = 100;// AIOBE
            }
            catch(ArrayIndexOutOfBoundsException e){
                    System.out.println("Array exception "+e);
            }

        }
        catch(ArithmeticException e){
            System.out.println(e);
        }
        finally{
            System.out.println("Statement from final block");
        }
        System.out.println("Statement ");

    }
    
}
