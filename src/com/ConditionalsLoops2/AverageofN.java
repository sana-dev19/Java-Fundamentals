package com.ConditionalsLoops2;
import java.util.Scanner;
public class AverageofN {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("How many numbers? ");
		int n=sc.nextInt();
		int sum=0;
		for(int i=1;i<=n;i++) {
			System.out.print("Enter a number: ");
			int num=sc.nextInt();
			sum=sum+num;
		}
		double average=sum/(double)n;
		System.out.print("The Average of numbers is:" +average );
	}
}
