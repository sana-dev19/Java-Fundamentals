package com.functions;
import java.util.Scanner;
public class NumberPalindrome {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter your number:");
		int num=sc.nextInt();	
		IsPalindrome(num);
	}
	public static void IsPalindrome(int num) {
		int original=num;
		int reverse=0;
		while(num>0) {
			int digit=num%10;
			reverse=reverse*10+digit;
			num=num/10;
		}
		if(original==reverse) {
			System.out.print("It's a Palindrome Number!");
		}
		else {
			System.out.print("Not a Palindrome Number!");
		}
	}

}
