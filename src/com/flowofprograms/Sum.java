package com.flowofprograms;
import java.util.Scanner;
public class Sum{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in) ;
		int sum=0;
		while(true) {
			System.out.print("Enter a number:");
			String num=sc.next();
			if(num.equals("x")){
				break;
			}
			else {
				 sum=sum+Integer.parseInt(num);
				 System.out.println("Current Sum:");
			}
		}
		System.out.println("Final Sum:" +sum);
		
		}
}