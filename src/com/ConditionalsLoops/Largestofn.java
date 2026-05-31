package com.ConditionalsLoops;
import java.util.Scanner;
public class Largestofn {
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	int num;
	int largest=0;
	while(true) {
		System.out.print("Enter your number:");
		num=sc.nextInt();
		if(num==0) {
			break;
		}
		if(num>largest) {
			largest=num;
		}
	}
	System.out.print("The Largest Number among all numbers: "+largest);
	}
}
