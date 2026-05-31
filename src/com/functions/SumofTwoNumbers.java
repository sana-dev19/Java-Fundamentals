package com.functions;
import java.util.Scanner;
public class SumofTwoNumbers {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter your first number:");
		int num1=sc.nextInt();
		System.out.print("Enter your second number:");
		int num2=sc.nextInt();
		int result=Sum(num1,num2);
		System.out.println("The Sum of "+num1+" and"+num2+" is:"+result);
	}
	public static int Sum(int num1,int num2) {
		int Sum=num1+num2;
		return Sum;
	}

}
