package com.ConditionalsLoops;
import java.util.Scanner;
public class EquilateralTrianglePerimeter{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Side of Triangle: ");
		double side = sc.nextDouble();
		double perimeter =  3*side;
		System.out.println("Perimeter of Equilateral Triangle is: " + perimeter);
	}
}