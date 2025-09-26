package com.codegym.operators;

public class Logic {
    public static void main(String[] args) {
        // AND operator (&&)
        int a1 = 3;
        int b1 = 5;
        int c1 = 1;
        boolean d1 = a1 > b1 && a1 < c1 && b1 > c1;
        System.out.println(d1);

        // OR operator (||)
        int a2 = 3;
        int b2 = 5;
        int c2= 1;
        boolean d2 = a2 > b2 || a2 < c2 || b2 > c2;
        System.out.println(d2);
    }
}
