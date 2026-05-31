package com.flowofprograms;
import java.util.Scanner;
public class LCM {
	public static void main(String[] args) {
		Scanner input =new Scanner(System.in);
		System.out.print("Enter two numbers:");
		int a=input.nextInt();
		int b=input.nextInt();
		int maxi=Math.max(a, b);
		while(true) {
			if(maxi%a==0 && maxi%b==0) {
				System.out.println("LCM is "+maxi);
				break;
			}
			else {
				maxi=maxi+1;
			}
		}
	}
}
