package com.ConditionalsLoops;
import java.util.Scanner;
public class ParallelogramArea {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter base,height of the paralellogram:");
		double base=sc.nextDouble();
		double height=sc.nextDouble();
		double area=base*height;
		System.out.println("Area of the Parallelogram is: " +area);
	}
}