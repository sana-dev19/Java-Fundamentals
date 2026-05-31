package com.firstjava;
import java.util.Scanner;
public class CurrencyRupeesToUSD {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Currency in Rupees : ");
		double currency_in_rupees=sc.nextDouble();
		double usd=currency_in_rupees/83;
		System.out.println("Currency in USD is :" +usd);
		
		
	}

}
