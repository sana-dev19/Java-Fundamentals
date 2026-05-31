package com.ConditionalsLoops;
import java.util.Scanner;
public class CylinderVolume {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter radius & height of the cylinder: ");
		double radius=sc.nextDouble();
		double height=sc.nextDouble();
		double volume=Math.PI*radius*radius*height;
		System.out.print("The volume of the cylinder is:" +volume);
		
	}
}