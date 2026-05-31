package com.ConditionalsLoops;
import java.util.Scanner;
public class RectanglePerimeter {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Length& Breadth of the Rectangle:");
		double l=sc.nextDouble();
		double b=sc.nextDouble();
		double perimeter=2*(l+b);
		System.out.print("Perimeter of the Rectangle is:" +perimeter);
	}

}
