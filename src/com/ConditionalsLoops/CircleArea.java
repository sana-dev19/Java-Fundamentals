package com.ConditionalsLoops;
import java.util.Scanner;
public class CircleArea {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Radius of the Circle:");
		double radius=sc.nextDouble();
		double area=Math.PI*radius*radius;
		System.out.println("Area of the Circle is: " +area);	
	}
}
