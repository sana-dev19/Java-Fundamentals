package com.Arrays;
import java.util.Scanner;
public class SwapElementsofArray {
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
		Swap(arr,0,1);
	}
	public static void Swap(int[] arr,int firstIndex,int secondIndex) {
		int temp=arr[firstIndex];
		arr[firstIndex]=arr[secondIndex];
		arr[secondIndex]=temp;	
		System.out.print("Array After Swap: ");
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i] +" ");
		}
		
	}

}
