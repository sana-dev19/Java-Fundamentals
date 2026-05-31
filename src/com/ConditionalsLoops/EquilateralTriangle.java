package com.ConditionalsLoops;
import java.util.Scanner;
public class EquilateralTriangle{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Side of Triangle: ");
		double side = sc.nextDouble();
		double area = (Math.sqrt(3) / 4) * side * side;
		System.out.println("Area of Equilateral Triangle is: " + area);
		sc.close();
	}
}