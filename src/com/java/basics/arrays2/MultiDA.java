package com.java.basics.arrays2;
import java.util.Scanner;

public class MultiDA {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i,j;
		int [][] arr=new int[3][3];
		Scanner sc= new Scanner(System.in);
		for(i = 0; i < 3; i++) {
			for(j=0; j < 3; j++) {
				arr[i][j]=sc.nextInt();
			}
			 	
			}
		System.out.println("The Given values are");
		for( i = 0; i < 3; i++) {
			for(  j = 0; j < 3; j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		
}

}
