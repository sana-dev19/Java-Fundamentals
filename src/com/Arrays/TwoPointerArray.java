package com.Arrays;
import java.util.Scanner;
public class TwoPointerArray {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the size of an Array:");
		int size=sc.nextInt();
		int[] arr=new int[size];
		System.out.print("Enter Elements of the Array: ");
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}	
		System.out.print("Array Before Swap :");
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i] +" ");
		}
		System.out.println();
		System.out.println();
		Reverse(arr);
	}
	static void Reverse(int[] arr) {
		int start=0;
		int end=arr.length-1;
		System.out.print("Array After Swap: ");
		while(start<end) {
			Swap(arr,start,end);
			start++;
			end--;		
		}
	}
	static void Swap(int[] arr,int firstIndex,int secondIndex) {
		int temp=arr[firstIndex];
		arr[firstIndex]=arr[secondIndex];
		arr[secondIndex]=temp;	
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i] +" ");
		}		
	}
}
