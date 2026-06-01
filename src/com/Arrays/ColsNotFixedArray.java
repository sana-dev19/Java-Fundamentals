package com.Arrays;
import java.util.Arrays;
import java.util.Scanner;
public class ColsNotFixedArray {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter number of rows: ");
		int rows=sc.nextInt();
		int[][] arr=new int[rows][] ;//Here we just declared no.of.rows
		for(int i = 0; i < arr.length; i++) {
		    System.out.print("Enter columns for row " + i + ": ");
		    int cols = sc.nextInt();

		    arr[i] = new int[cols];
		}
		System.out.print("Enter the Elements of the Array: ");
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				arr[i][j]=sc.nextInt();
			}
		}
		System.out.println("Here's your 2D Array of Different Column Size: ");
		for(int[] input:arr) {
			System.out.print(Arrays.toString(input));
			System.out.println();
		}
	}

}
