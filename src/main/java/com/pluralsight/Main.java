package com.pluralsight;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        System.out.println("Enter the first number: ");
        int firstNumber = scanner.nextInt();
        System.out.println("Enter the second number: ");
        int secondNumber = scanner.nextInt();

        System.out.println("Possible Calculations: ");
        System.out.println("(A)dd: " + firstNumber + secondNumber);
        System.out.println("(S)ubtraction: " + (secondNumber - firstNumber));
        System.out.println("(D)ivision: " + (secondNumber / firstNumber));
        System.out.println("(M)ultiplication: " + (secondNumber * firstNumber));

        System.out.println("Please select an option: ");
        String option = scanner.next();
        System.out.println("(M)ultiplication: " + (secondNumber * firstNumber));
    }
}
