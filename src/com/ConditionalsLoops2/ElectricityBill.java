package com.ConditionalsLoops2;
import java.util.Scanner;
public class ElectricityBill {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter units of the electricity: ");
		int units=sc.nextInt();
		int bill=0;
		if(units<=100) {
			bill=units*10;
		}
		else if(units<=200) {
			bill=units*15;
		}
		else if(units<=300) {
			bill=units*20;
		}
		else {
			bill=units*25;
		}
		System.out.println("The total amount of bill is:  "+bill);
	}
}
