package com.functions;
import java.util.Scanner;
public class PrimebwTwoNumbers {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter your first number: ");
		int start=sc.nextInt();
		System.out.print("Enter your other number:");
		int end=sc.nextInt();
		System.out.print("The prime numbers between "+start+" and "+end+" are: " );
		PrimesBtw(start,end);
		
	}
	public static void PrimesBtw(int start,int end) {
		for(int i=start;i<=end;i++) {
			if(IsPrime(i)) {
	            System.out.println(i);
	        }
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
