package com.functions;
import java.util.Scanner;
public class Prime {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a Number:");
		int  number=sc.nextInt();
		if(IsPrime(number)) {
			System.out.print("It's a Prime Number!");
		}
		else {
			System.out.print("Not a Prime Number!");
		}	
	}
	public static boolean IsPrime(int number) {
		if(number<=1) {
			return false;
		}
		else {
			for(int i=2;i<number;i++) {
				if(number % i==0) {
					return false;
				}
			}
			return true;
		}
		
	}

}
