package com.ConditionalsLoops2;
import java.util.Scanner;
public class ReverseString {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a String:");
		String str=sc.nextLine();
		String reverse=stringreverse(str);
		System.out.print("Reverse of a string is: " +reverse);	
	}
	public static String stringreverse(String str) {
		
		String original=str;
		String reverse="";
		for(int i=str.length()-1;i>=0;i--) {
			 reverse = reverse + str.charAt(i);
		}
		return reverse;
	}
}
