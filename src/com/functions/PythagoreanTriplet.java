package com.functions;
import java.util.Scanner;
public class PythagoreanTriplet {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Triplets:");
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=sc.nextInt();
		Pythagorean(a,b,c);
		
	}
	public static void Pythagorean(int a,int b,int c){
		if(a*a+b*b==c*c) {
			System.out.print("A given triplet is a Pythagorean triplet. ");
		}
		else {
			System.out.print("A given triplet is Not a Pythagorean triplet. ");
		}
		
	}
	

	

}
