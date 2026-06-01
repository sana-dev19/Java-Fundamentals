package com.Arrays;
import java.util.ArrayList;
import java.util.Scanner;
public class MultiArrayList {
	public static void main(String[] args) {
		Scanner in=new Scanner(System.in);
		ArrayList<ArrayList<Integer>> list=new ArrayList<>();
		//initialisation
		for(int i=0;i<3;i++) {
			list.add(new ArrayList<>());
		}
		System.out.print("Enter ArrayList Elements : ");
		//add elements 
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				list.get(i).add(in.nextInt());
			}
		}
		System.out.println("This is the example of MultiDimensional Array List: ");
		System.out.print(list);
	}	
}
