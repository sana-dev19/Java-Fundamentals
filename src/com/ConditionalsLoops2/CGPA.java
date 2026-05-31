package com.ConditionalsLoops2;
import java.util.Scanner;
public class CGPA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number of Subjects: ");
        int n = sc.nextInt();
        double sum = 0;
        for(int i = 1; i <= n; i++) {
            System.out.print("Enter Grade Point of Subject " + i + ": ");
            double gp = sc.nextDouble();
            sum = sum + gp;
        }
        double cgpa = sum / n;
        System.out.println("CGPA = " + cgpa);
    }
}