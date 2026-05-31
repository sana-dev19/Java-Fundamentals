package com.firstjava;
import java.util.Scanner;
public class EvenOdd {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a Number:");
		int num=sc.nextInt();
		if(num %2 ==0) {
			System.out.println("Entered Number is 'Even'");
		}
		else {
			System.out.println("Entered Number is 'Odd'");
		}
		
	}
}
