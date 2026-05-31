package com.ConditionalsLoops;
import java.util.Scanner;
public class RhombusArea {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter First and Second Diagonal: ");
		double d1 = sc.nextDouble();
		double d2 = sc.nextDouble();
		double area = (1.0 / 2) * d1 * d2;
		System.out.println("Area of Rhombus is: " + area);
		sc.close();
	}
}