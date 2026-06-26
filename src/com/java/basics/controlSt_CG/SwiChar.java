package com.java.basics.controlSt_CG;

import java.io.IOException;
import java.util.*;

public class SwiChar {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the char value");
		String str="";
		char ch=(char)(System.in.read());
		switch(ch) {
		case 'a':
		case 'e':
		case 'i':
		case 'o':
		case 'u':
		case 'A':
		case 'E':
		case 'I':
		case 'O':
		case 'U':
		
		{
			System.out.println("It is vowel");
			break;
		}
		default:{
			System.out.println("consonent");
		}

	}

}
