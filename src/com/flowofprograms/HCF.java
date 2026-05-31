package com.flowofprograms;
import java.util.Scanner;
public class HCF {
	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		System.out.println("Enter First Number:");
		int a=input.nextInt();
		System.out.println("Enter Second Number:");
		int b=input.nextInt();
		int i=1;
		int small=Math.min(a, b);
		for(i=small;i>=1;i--) {
			if(a%i==0 && b%i==0) {
				break;
			}
		}
		System.out.println("HCF of"+a+" "+"and"+" "+b+"is"+" "+i);
	}
}
