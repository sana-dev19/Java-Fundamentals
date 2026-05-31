package com.functions;
import java.util.Scanner;
public class ProductofTwoNumbers {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter your first number:");
		int num1=sc.nextInt();
		System.out.print("Enter your second number: ");
		int num2= sc.nextInt();
		int answer=Product(num1,num2);
		System.out.print("The Product of "+num1+" and "+num2 +"is: "+answer);
	}
	public static int Product(int num1,int num2) {
		return num1*num2;
	}

}
