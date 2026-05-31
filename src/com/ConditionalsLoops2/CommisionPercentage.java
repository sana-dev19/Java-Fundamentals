package com.ConditionalsLoops2;
import java.util.Scanner;
public class CommisionPercentage {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter sales amount:");
		int salesamount= sc.nextInt();
		System.out.print("Enter commission rate(%): ");
		int rate=sc.nextInt();
		double commissionamount=(salesamount*rate)/100.0;
		double commissionpercentage=(commissionamount/salesamount)*100.0;
		System.out.print(" Commision Percentage:" +commissionpercentage +"%" );
	}

}
