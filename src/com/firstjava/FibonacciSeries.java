package com.firstjava;
import java.util.Scanner;
public class FibonacciSeries {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Number:");
		int num=sc.nextInt();
		int a=0;
		int b=1;
		System.out.print("Fibonnaci Series of "+num+" is :" );
		for(int i=0;i<=num;i++) {
			 System.out.print(a+" ");
			    int next = a + b;
			    a = b;
			    b = next;			
		}				
	}
}
