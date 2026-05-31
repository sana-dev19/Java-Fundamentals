package com.ConditionalsLoops2;
import java.util.Scanner;
public class DepreciationValue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Original Value: ");
        double originalValue = sc.nextDouble();
        System.out.print("Enter Depreciation Rate (%): ");
        double rate = sc.nextDouble();
        System.out.print("Enter Number of Years: ");
        int years = sc.nextInt();
        double value = originalValue * Math.pow((1 - rate / 100.0), years);
        System.out.println("Value after Depreciation: " + value);
    }
}