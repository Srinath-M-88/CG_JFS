package com.java.basics.controlSt_CG;
import java.util.Scanner;

public class Sth {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the num value");
		int num=sc.nextInt();
		switch(num) {
		case 1:{
			System.out.println("It is one");
			break;
		}
		case 2:{
			System.out.println("It is two");
			break;
		}
		case 3:{
			System.out.println("It is three");
			break;
		}
		case 4:{
			System.out.println("It is four");
			break;
		}
		case 5:{
			System.out.println("It is five");
			break;
		}
		default:{
			System.out.println("It is not in five nums");
		}
		}
		

	}

}
