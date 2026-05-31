package com.ConditionalsLoops2;
import java.util.Scanner;
public class PrintSum{
	public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			int negativeSum = 0;
			int positiveEvenSum = 0;
			int positiveOddSum = 0;
			while(true) {
				System.out.print("Enter a number: ");
				int num = sc.nextInt();

				if(num == 0) {
					break;
				}

				if(num < 0) {
					negativeSum += num;
				}
				else if(num % 2 == 0) {
					positiveEvenSum += num;
				}
				else {
					positiveOddSum += num;
				}
			}

			System.out.println("Negative Sum = " + negativeSum);
			System.out.println("Positive Even Sum = " + positiveEvenSum);
			System.out.println("Positive Odd Sum = " + positiveOddSum);
	}
}