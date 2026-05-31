package com.ConditionalsLoops;
import java.util.Scanner;
public class CirclePerimeter {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Radius of the Circle:");
		double radius=sc.nextDouble();
		double perimeter=2*Math.PI*radius;
		System.out.println("Perimeter of the Circle is: " +perimeter);	
	}
}

