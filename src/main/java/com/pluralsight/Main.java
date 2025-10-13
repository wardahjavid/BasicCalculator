package com.pluralsight;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        System.out.println("Enter the first number: ");
        double num1 = scanner.nextDouble();
        System.out.println("Enter the second number: ");
        double num2 = scanner.nextDouble();

        System.out.println("\nPossible Calculations: ");
        System.out.println("(A)dd: ");
        System.out.println("(S)ubtract: ");
        System.out.println("(D)ivide: ");
        System.out.println("(M)ultiply: ");

        System.out.println("Please select an option: ");
        String option = scanner.next();
        double result = num1 * num2;
        System.out.println("\n" + num1 + "*" + num2 + "=" + result);

        scanner.close();

    }
}
