package com.firstjava;
import java.util.Scanner;
public class FindLargest {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter two numbers:");
		int a=sc.nextInt();
		int b=sc.nextInt();
		if(a>b) {
			System.out.println(+a+" "+"is"+" "+"the"+" "+"Largest "+"Number");
		}
		else {
			System.out.println(+b+" "+"is"+" "+"the"+" "+"Largest "+"Number");
		}
		//int max=Math.max(a,b);
	}

}
