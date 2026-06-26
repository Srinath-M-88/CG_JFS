package com.java.basics.controlStmts;
import java.util.Scanner;

public class patt1 
{
	public static void main(String[] args)
	{
		Scanner sc= new Scanner(System.in);
		int a=sc.nextInt();
		
		for(int i=a;i>=1;i--) {// code for no of lines
			for(int j=i;j>=1;j--) {//for numbers
				System.out.print(j);
				
			}
			System.out.println();
		}
	}
}
