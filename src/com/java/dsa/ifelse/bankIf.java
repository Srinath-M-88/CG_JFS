package com.java.dsa.ifelse;
import java.util.Scanner;

public class bankIf {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int bal=500;
		Scanner sc= new Scanner(System.in);
		int withdr=sc.nextInt();
		
		if(withdr<=bal) {
			System.out.println("withdraw successful");
		}
		else {
			System.out.println("no");
		}
	}

}
