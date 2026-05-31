package com.firstjava;
import java.util.Scanner;
public class CalculateValue {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Hello user!,I'm your mini Calculator :(");
		System.out.print("Enter two numbers:");
		int num1=sc.nextInt();
		int num2=sc.nextInt();
		System.out.print("Enter any operator(+,-,*,/,%):");
		String op=sc.next();
		if(op.equals("+")) {
			int Sum=num1+num2;
			System.out.println("The Sum of"+" "+num1+" "+"and"+" "+num2+" "+"is"+" "+Sum);
		}
		else if(op.equals("-")){
			int Difference=num1-num2;
			System.out.println("The Difference of"+" "+num1+" "+"and"+" "+num2+" "+"is"+" "+Difference);						
		}
		else if(op.equals("*")){
			int Product=num1*num2;
			System.out.println("The Product of"+" "+num1+" "+"and"+" "+num2+" "+"is"+" "+Product);						
		}
		else if(op.equals("/")){
			int Division=num1/num2;
			System.out.println("The Division of"+" "+num1+" "+"and"+" "+num2+" "+"is"+" "+Division);						
		}
		else if(op.equals("%")){
			int Modulus=num1%num2;
			System.out.println("The Modulus of"+" "+num1+" "+"and"+" "+num2+" "+"is"+" "+Modulus);						
		}
		else {
			System.out.println("Invalid Operator!!");
		}
	}

}
