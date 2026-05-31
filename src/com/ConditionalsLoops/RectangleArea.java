package com.ConditionalsLoops;
import java.util.Scanner;
public class RectangleArea {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Breadth,Height of the Rectangle:");
		double breadth=sc.nextDouble();
		double height=sc.nextDouble();
		double area=breadth*height;
		System.out.println("Area of the Rectangle is: " +area);	
	}
}