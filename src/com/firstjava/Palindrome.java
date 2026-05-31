package com.firstjava;
import java.util.Scanner;
public class Palindrome {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter any String/Word:");
		String text=sc.next();
		String reverse="";
		for(int i=text.length()-1;i>=0;i--) {
			reverse=reverse+text.charAt(i);
		}
		if(text.equals(reverse)) {
			System.out.print("It is a Palindrome!");	
		}
		else {
			System.out.print("Not a Palindrome!");	
		}
	}

}
