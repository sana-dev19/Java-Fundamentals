package com.ConditionalsLoops;
import java.util.Scanner;
public class ParallelogramPerimeter {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter side,base of the Parallelogram:");
		double a=sc.nextDouble();
		double b=sc.nextDouble();
		double perimeter=2*(a+b);
		System.out.print("Perimeter of the Parallelogram is: " +perimeter);
	}
}
