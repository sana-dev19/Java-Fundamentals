package com.ConditionalsLoops;
import java.util.Scanner;
public class PrismVolume {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter area of the base & height of the prism: ");
		double B=sc.nextDouble();
		double h=sc.nextDouble();
		double volume=B*h;
		System.out.print("The volume of the prism is:" +volume);
		
	}
}