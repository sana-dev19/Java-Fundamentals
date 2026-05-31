package com.ConditionalsLoops2;
import java.util.Scanner;
public class PowerofNumber {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a number:");
		int num=sc.nextInt();
		System.out.print("Enter a power:");
		int n=sc.nextInt();
		int power=(int)Math.pow(num, n);
		System.out.print("Answer is:" +power);
		
	}

}
