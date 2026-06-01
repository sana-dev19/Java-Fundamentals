package com.Arrays;
public class MutableArray {
	public static void main(String[] args) {
		int[] array;
		array=new int[5];
		array[0]=10;
		array[1]=20;
		array[2]=30;
		array[3]=40;
		array[4]=50;
		System.out.println("Elements of the Array is : ");
		for(int element:array) {
			System.out.println(element +" ");			
		}
		Change(array);
		System.out.println("After Change(),Elements of the Array is :");
				for(int element:array) {
					System.out.println(element +" ");			
				}
	}
	public static void Change(int[] array) {
		array[4]=60;
	}
}
