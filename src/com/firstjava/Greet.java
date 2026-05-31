package com.firstjava;
import java.util.Scanner;
public class Greet {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Hey..Can I Know Your Name Please?");
		String name=sc.nextLine();
		System.out.println("HELLO,"+" "+name+"!");			
	}
}
