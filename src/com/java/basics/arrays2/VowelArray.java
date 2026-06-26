package com.java.basics.arrays2;
import java.util.Scanner;


public class VowelArray {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int n= sc.nextInt();
		char arr[]=new char[n];
		for(int j=0;j<arr.length;j++){
			arr[j]=sc.next().charAt(0);
		}
		//char [] a= {'a','b','c','d','e','f','g','h','i','j','k'};
		// TODO Auto-generated method stub
		for(char i:arr) {
			switch(i){
			case 'a':
			case 'e':
			case 'i':
			case 'o':
			case 'u':
				System.out.println(i);
				break;
				
			}
			
		}
	}

}
