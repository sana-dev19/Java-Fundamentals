package com.ConditionalsLoops2;
import java.util.Scanner;
public class DiscountofProduct {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the Price of the Product:" );
		int price=sc.nextInt();
		System.out.print("Enter the Discount(%) for the Product:");
		int discount=sc.nextInt();
		double discountamount=(price*discount)/100.0;
		double finalp=price-discountamount;
		System.out.print("Final Price of the Product:" +finalp);
	}

}
