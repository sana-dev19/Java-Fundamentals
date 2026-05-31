package com.ConditionalsLoops;
import java.util.Scanner;
public class SubtractProductSum {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a number:");
		int num=sc.nextInt();
		int product=1;
		int sum=0;
		int digit;
		while(num > 0) {
			digit = num % 10;
		    product = product * digit;
		    sum = sum + digit;
		    num = num / 10;
		}
		int difference=product-sum;
		System.out.println("The difference of product and sum of the digits :" +difference);		
	}
}
