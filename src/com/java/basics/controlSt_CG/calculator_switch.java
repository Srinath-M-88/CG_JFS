package com.java.basics.controlSt_CG;
import java.util.Scanner;
import java.io.IOException;

public class calculator_switch {

	public static void main(String[] args) throws IOException{
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number 1");
		int a=sc.nextInt();
		System.out.println("Enter the number 2");
		int b= sc.nextInt();
		System.out.println("Enter the operation to be performed, like +,-,*,/,%");// code for string as input
																				//String str=sc.next();
																				//switch(str){
																										
		String str="";
		char ch=(char)(System.in.read());
		int result=0;
		
			switch(ch) {
			case '+':{
				result=a+b;
				System.out.println("the value is "+result);
				break;
			}
			case '-':{
				result=a-b;
				System.out.println("the value is "+result);
				break;
			}
			case '*':{
				result=a*b;
				System.out.println("the value is "+result);
				break;
			}
			case '/':{
				result=a/b;
				System.out.println("the value is "+result);
				break;
			}
			case '%':{
				result=a%b;
				System.out.println("the value is "+result);
				break;
			
			}
			
			default:{
				System.out.println("invalid opt");
			}
		}
		
		
		
	}

}
