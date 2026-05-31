package com.flowofprograms;
import java.util.Scanner;
public class TableofaNumber {
	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		System.out.print("Hey,please enter a number:");
		int num=input.nextInt();
		System.out.println("Multiplication Table of"+" "+num +" "+"is");
		for(int i=1;i<=10;i++) {
			int result=num*i;
			System.out.println(+num +"x" +i+"="+result);
		}
	}
}
