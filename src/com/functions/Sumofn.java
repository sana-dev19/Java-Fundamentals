package com.functions;
import java.util.Scanner;
public class Sumofn {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter your number:");
		int num=sc.nextInt();
		int result=Sumofnat(num);
		System.out.println("The Sum of "+num+" Natural Numbers is: "+result);
	}
	public static int Sumofnat(int num) {
		int sum=0;
		for(int i=1;i<num;i++) {
			sum=sum+i;
		}
		return sum;
	}
}
