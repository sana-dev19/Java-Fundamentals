package com.firstjava;
import java.util.Scanner;
public class Amstrong {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter two numbers:");
		int num1=sc.nextInt();
		int num2=sc.nextInt();
		boolean found=false;
		for(int i=num1;i<=num2;i++) {
			int num=i;
			int sum=0;
			while(num>0) {
				int digit=num%10;
				sum=sum+(digit*digit*digit);
				num=num/10;
			}
			if(sum==i) {
				found=true;
				System.out.println("Amstrong Number: "+i);
			}
		}
		if(found==false) {
			System.out.println("There are no Amstrong Numbers between them :/");
		}
	}
}