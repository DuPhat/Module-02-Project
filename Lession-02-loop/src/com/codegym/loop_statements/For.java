package com.codegym.loop_statements;

import java.util.Scanner;

public class For {
    private final static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Enter từ 1 đến 10: ");
        String n = scanner.nextLine();
        int number = Integer.parseInt(n);
        
        for (int i = 1; i <= 10; i++){
            int result = number * i;
            System.out.println(number + "x" + i + "=" + result);
        }
        scanner.close();
    }
}
