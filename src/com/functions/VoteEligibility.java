package com.functions;
import java.util.Scanner;
public class VoteEligibility {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter your Age:");
		int age=sc.nextInt();
		if(Voting(age)) {
			System.out.print("You are eligible to vote!");
		}
		else {
			System.out.print("You are not eligible to vote!");
		}
	}
	public static boolean Voting(int age) {
		   return age >= 18;
	}
}
