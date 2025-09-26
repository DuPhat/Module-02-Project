package com.codegym.condition;

public class ifStatements {
    public static void main(String[] args) {
        int a = 3;

        // 1. if
        if (a > 2) {
            System.out.println("Hello Java");
        }

        // 2. if-else
        if (a > 2) {
            System.out.println("Hello Java");
        } else {
            System.out.println("Hello World");
        }

        // 3. nested if
        int b = 2;
        if (a > 2) {
            if (b > 1) {
                System.out.println("Hello Java Core");
            } else {
                System.out.println("Hello Java OOP");
            }
        } else {
            System.out.println("Hello Spring");
        }

        // 4. ladder if
        if (a > 2) {
            System.out.println("Hello Java");
        } else if (a > 1) {
            System.out.println("Hello World");
        } else {
            System.out.println("Hello Spring");
        }
    }
}
