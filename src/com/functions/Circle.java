package com.functions;
import java.util.Scanner;
public class Circle {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Radius of the Circle: ");
		double radius=sc.nextDouble();
		double area=CircleArea(radius);
		System.out.println("Area of the Circle is :" +area);
		double circumference=CircleCircunference(radius);
		System.out.println("Circumference of the Circle is :"+circumference);
	}
	public static double CircleArea(double radius) {
		return Math.PI*radius*radius;
	}
	public static double CircleCircunference(double radius) {
		return 2*Math.PI*radius;
	}
}
