package com.ConditionalsLoops;
import java.util.Scanner;
public class CurvedSurfaceAreaofCylinder {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter radius & height of the cylinder: ");
		double radius=sc.nextDouble();
		double height=sc.nextDouble();
		double csa=2*Math.PI*radius*height;
		System.out.print("The Curved SurfaceArea of the Cylinder is:" +csa);
		
	}
}