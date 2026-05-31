package com.ConditionalsLoops2;
import java.util.Scanner;
public class VowelorConstant {
	public static void main (String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter an alphabet:");
		char ch=sc.next().charAt(0);
		if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
			System.out.print("It's a Vowel! " );
		}
		else{
			System.out.print("It's a Consonant! " );
		}
		
	}
}
