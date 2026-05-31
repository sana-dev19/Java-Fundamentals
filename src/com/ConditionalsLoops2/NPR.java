package com.ConditionalsLoops2;
import java.util.Scanner;
public class NPR {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Total No.of Items:");
		int n=sc.nextInt();
		int N=factorial(n);
		System.out.println("Factorial of n! is:" +N);
		System.out.println("Selected Items:");
		int r=sc.nextInt();	
		int n_r=n-r;
		int N_R=factorial(n_r);
		System.out.println("Factorial of (n-r)! is:" +N_R);
		double npr = (double) N / (N_R);
		System.out.println("nPr Value: " +npr);
	}
	public static int factorial(int num) {
		int fact=1;
		for(int i=1;i<=num;i++) {
			fact=fact*i;
		}
		return fact;
	}
}
