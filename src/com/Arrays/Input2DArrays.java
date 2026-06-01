package com.Arrays;
import java.util.Arrays;
import java.util.Scanner;
public class Input2DArrays {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Number of Rows,Columns of the Array: ");
		int rows=sc.nextInt();
		int cols=sc.nextInt();
		int[][] arr=new int[rows][cols] ;
		System.out.print("Enter the Elements of the Array: ");
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				arr[i][j]=sc.nextInt();
			}
		}
		System.out.println("Here's your 2D Array: ");
		for(int[] input:arr) {
			System.out.print(Arrays.toString(input));
			System.out.println();
		}
	}

}
