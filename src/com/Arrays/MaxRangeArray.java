package com.Arrays;
import java.util.Scanner;
public class MaxRangeArray {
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
		System.out.print("Maximum Element in the Array is: "+maximum );
		System.out.println();
		System.out.print("Enter the Index Range(a,b) : ");
		int start=sc.nextInt();
		int end=sc.nextInt();
		int maxrange=MaxRange(arr,start,end);
		System.out.print("Maximum Element from the Range in the Array is:" +maxrange);
	}
	public static int MaxRange(int[] arr,int start,int end) {
		if(arr==null) {
			return -1;
		}
		System.out.println();
		int maxval=arr[start];
		for(int i=start;i<=end;i++) {
			if(arr[i]>maxval) {
				maxval=arr[i];
			}
		}
		return maxval;
	}
	public static int max(int[] arr) {
		if(arr.length==0) {
			return -1;
		}
		int maxvalue=arr[0];
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>maxvalue) {
				maxvalue=arr[i];
			}
		}
		return maxvalue;
	}
}