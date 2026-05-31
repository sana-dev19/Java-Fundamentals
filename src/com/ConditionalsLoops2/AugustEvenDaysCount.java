package com.ConditionalsLoops2;
import java.util.Scanner;
public class AugustEvenDaysCount {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int count=0;
		for(int i=1;i<=31;i++) {
			if(i %2==0) {
				count++;
			}
		}
		System.out.print("Count :"+count);
	}
}
