package com.codegym.declare_array;

import java.util.Scanner;

public class DelareArray2 {

    private final static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Please enter n: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        
        System.out.println("Please input element of array: ");
        for (int i = 0; i < n; i++) {
            System.out.print("a[" + i + "] = ");
            arr[i] = scanner.nextInt();
        }
        
        System.out.print("Length of array is: " + arr.length);
        System.out.println("\nThe element of array: ");
        for (int i = 0; i < n; i++) {
            System.out.print("a[" + i + "] = " + arr[i] + "\n");
        }
    }
}
