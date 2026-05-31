package com.ConditionalsLoops;
import java.util.Scanner;
public class ConeVolume {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter radius & height of the cone: ");
		double radius=sc.nextDouble();
		double height=sc.nextDouble();
		double volume=(1.0/3)*Math.PI*radius*radius*height;
		System.out.print("The volume of the cone is:" +volume);
		
	}
}
