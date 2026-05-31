package com.functions;
import java.util.Scanner;
public class MaxMin {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter three numbers: ");
		int first=sc.nextInt();
		int second=sc.nextInt();
		int third=sc.nextInt();
		int largest=largest(first,second,third);
		int smallest=smallest(first,second,third);
		System.out.println("The largest of three numbers " +first +" " +second +" "+third+" " +"is"+" "+largest);
		System.out.println("The smallest of three numbers " +first +" " +second +" "+third+" " +"is"+" "+smallest);
	}
	public static int largest(int first,int second,int third) {
		int max=first;
		if(second>max) {
			max=second;	
		}
		if(third>max) {
			max=third;
		}
		return max;
	}
	public static int smallest(int first,int second,int third) {
		int min=first;
		if(second<min) {
			min=second;
		}
		if(third<min) {
			min=third;
		}
		return min;
	}
	
}
