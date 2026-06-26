package com.java.dsa.ifelse.Exceptions;

public class ZeroDivideExp {     
    public static void main(String[] args) {
        try{
            int a[]= new int[6];
        a[6]=94;
        int div =78/0;
        String s="234";
        int x =Integer.parseInt(s);
        System.out.println(s.length());
        System.out.println("no error: "+s+" "+x);


        }
        catch(ArithmeticException e){
            System.out.println("Arithmetic exception");


        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Array input outofbound exception");

            
        }
        finally{
            System.out.println("Perfectly executed");
        }
        System.out.println("The next 1000 lines");
    } 
}
