package com.java.basics.arrays2;
import java.util.*;

public class StringPalendrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan= new Scanner(System.in);
		
		String str=scan.next();
			char[] str1=str.toCharArray();
			 String s="";
			 for(int j=str1.length-1;j>=0;j--) {
				 s=s+str.charAt(j);
		}
			 if(str.equals(s)) {
				 System.out.println("Palindrome");
			 }
			 else {
				 System.out.println("not");
			 }

	}

}
