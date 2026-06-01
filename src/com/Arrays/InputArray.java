package com.Arrays;
import java.util.Scanner;
public class InputArray {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the Size of the Array: ");
		int size =sc.nextInt();
		int arr[]=new int[size];
		System.out.print("Now,Enter the Elements of the Array:");
		for(int i=0;i< arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.print("Elements of the Array is :");
		for(int num:arr) {
			System.out.print(num +" ");
		}		
	}

}
