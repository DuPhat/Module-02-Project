package com.codegym.array_method;

import java.util.Scanner;

public class PrametersVsArgs {

    public static int sum (int a, int b) {
        // a, b: parameters
        return a + b;
    }
    private final static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("Enter number A:");
        int numberA = scanner.nextInt();
        System.out.println("Enter number B:");
        int numberB = scanner.nextInt();
        
        int totalAB = sum(numberA, numberB);
        System.out.println("Total of A, B is: " + totalAB);
    }
}
