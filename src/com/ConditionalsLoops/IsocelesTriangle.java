package com.ConditionalsLoops;
import java.util.Scanner;
public class IsocelesTriangle{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Equal Side and Base of Triangle: ");
		double side = sc.nextDouble();
		double base = sc.nextDouble();
		double area = (base / 4) * Math.sqrt((4 * side * side) - (base * base));
		System.out.println("Area of Isosceles Triangle is: " + area);
		sc.close();
	}
}