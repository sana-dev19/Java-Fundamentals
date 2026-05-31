package com.functions;
import java.util.Scanner;
public class DisplayGrades {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Your Marks(/100): " );
		int marks=sc.nextInt();
		String result=DisplayGrades(marks);
		System.out.println("Your Grade is : "+result);
	}
	public static String DisplayGrades(int marks) {
		String grade;
		if(marks>=91 && marks<=100) {
			grade="AA";	
		}
		else if(marks>=81) {
			grade="AB";
		}
		else if(marks>=71) {
			grade="BB";
		}
		else if(marks>=61) {
			grade="BC";
		}
		else if(marks>=51) {
			grade="CD";
		}
		else if(marks>=41) {
			grade="DD";
		}
		else {
			grade="FAIL!";
		}
		return grade;
	}
}
