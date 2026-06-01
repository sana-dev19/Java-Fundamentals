package com.Arrays;
public class CreatinganArray {
	public static void main(String[] args) {
		String name="sana";
		//To store similar datatypes we use arrays.In this code,I want to store marks of the student sana
		//Declaration of an Array
		//int[] marks;
		//marks=new int[5];
		int[] marks={89,98, 97, 89 ,99};
		System.out.print("Marks of "+name +" in five subjects: ");	
		for(int i=0;i<marks.length;i++) {
			System.out.print(marks[i] +",");
		}
	}

}
