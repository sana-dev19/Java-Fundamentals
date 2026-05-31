package com.ConditionalsLoops;
import java.util.Scanner;
public class  PyramidVolume {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter area of the base & height of the pyramid: ");
		double B=sc.nextDouble();
		double h=sc.nextDouble();
		double volume=(1.0/3)*B*h;
		System.out.print("The volume of the pyramid is:" +volume);
		
	}
}