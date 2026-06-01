package com.Arrays;
import java.util.Scanner;
public class MaxofArray {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the size of an Array:");
		int size=sc.nextInt();
		int[] arr=new int[size];
		System.out.print("Enter Elements of the Array: ");
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.print("Array: ");
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
		System.out.println();
		int maximum=max(arr);
		System.out.print("Maximum element in the Array is: "+maximum );
	}
	public static int max(int[] arr) {
		int maxvalue=arr[0];
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>maxvalue) {
				maxvalue=arr[i];
			}
		}
		return maxvalue;
	}
}