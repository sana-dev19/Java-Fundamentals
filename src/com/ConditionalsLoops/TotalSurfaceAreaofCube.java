package com.ConditionalsLoops;
import java.util.Scanner;
public class TotalSurfaceAreaofCube {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter side of the cube: ");
		double a=sc.nextDouble();
		double tsa=6*a*a;
		System.out.print("The Total Surface Area of the Cube is:" +tsa);
		
	}
}