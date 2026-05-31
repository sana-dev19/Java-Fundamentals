package com.ConditionalsLoops;
import java.util.Scanner;
public class RhombusPerimeter {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter side of the Rhombus:");
		double s=sc.nextDouble();
		double perimeter=4*s;
		System.out.print("Perimeter of the Rhombus is:" +perimeter);
	}
}
