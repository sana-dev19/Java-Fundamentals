package com.ConditionalsLoops;
import java.util.Scanner;
public class TriangleArea {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Base,Height of the Triangle:");
		double base=sc.nextDouble();
		double height=sc.nextDouble();
		double area=(1.0/2)*base*height;
		System.out.println("Area of the Triangle is: " +area);	
	}
}