package com.ConditionalsLoops;
import java.util.Scanner;
public class Sumuntil0 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int sum=0;
		while(true) {
			System.out.print("Enter your number:");
			int num=sc.nextInt();
			if(num==0) {
				break;
			}
			sum=sum+num;	
		}
		System.out.print("The sum of numbers you enetered till now is :"+sum);
		
	}

}
