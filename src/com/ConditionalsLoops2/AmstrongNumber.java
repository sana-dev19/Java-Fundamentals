package com.ConditionalsLoops2;
import java.util.Scanner;
public class AmstrongNumber {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a number : ");
		int num=sc.nextInt();
		int digit;
		int original=num;
		int sum=0;
		while(num>0) {
			digit=num%10;
			sum=sum+(digit*digit*digit);
			num=num/10;
		}
		if(sum==original) {
			System.out.print("It's an Amstrong Number");
		}
		else {
			System.out.print("Not an Amstrong Number");
		}
		
	}

}
