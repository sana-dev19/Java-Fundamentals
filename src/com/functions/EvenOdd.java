package com.functions;
import java.util.Scanner;
public class EvenOdd {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a Number: ");
		int number=sc.nextInt();
		if(Even(number)==1) {
			System.out.print("The number you entered "+number +" is Even." );
		}
		if(Odd(number)==1){
			System.out.print("The number you entered "+number +" is Odd." );	
		}
	}
	public static int Even(int number) {
		if(number%2==0) {
			return 1;
		}	
		return 0;
	}
	public static int Odd(int number) {
		if(number%2!=0) {
			return 1;
		}	
		return 0;
	}
}
