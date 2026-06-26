package com.java.basics.arrays2;
import java.util.Scanner;


public class MulDJagged {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i,j;
		int [][]arr=new int[4][];
//		Scanner sc = new Scanner(System.in);
//		int[][] arr = new int[4][];
//		
//		arr[0] = new int[3];
//		arr[1] = new int[5];
//		arr[2] = new int[2];
//		arr[3] = new int[4];
//		System.out.println("Enter Values: ");
//		for(int i=0; i<arr.length;i++) {
//			for(int j = 0; j<arr[i].length;j++) {
//				arr[i][j] = sc.nextInt();
//			}
//		}
		
		arr[0]=new int[3];
		arr[1]=new int[2];
		arr[2]=new int[4];
		arr[3]=new int[5];
		
		arr[0][0]=10;
		arr[0][1]=100;
		arr[0][2]=67;
		
		arr[1][0]=20;
		arr[1][1]=33;
		
		arr[2][0]=10;
		arr[2][1]=102;
		arr[2][2]=104;
		arr[2][3]=160;

		arr[3][0]=104;
		arr[3][1]=1;
		arr[3][2]=14;
		arr[3][3]=103;
		arr[3][4]=104;

		System.out.println("The Given values are");
		for(i=0;i<arr.length;i++) {
			for(j=0;j<arr[i].length;j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
	}

}
