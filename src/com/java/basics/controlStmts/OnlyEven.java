package com.java.basics.controlStmts;
import java.util.Scanner;

public class OnlyEven {

	public static void main(String [] args) {
		Scanner sc= new Scanner(System.in);
		int a=sc.nextInt();
		int i=1;
		while(i<=a) {
			if(i%2!=0) {
				i++;
				continue;
				
			}
			System.out.println(i);
			i++;
			
		}
	}
}
