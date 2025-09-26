package com.codegym.operators;

public class Increase {
    public static void main(String[] args) {
        int a1 = 3;
        if (a1++ > 3){
            a1++;
        }
        System.out.println(a1); //4

        int a2 = 3;
        if (++a2 > 3){
            ++a2;
        }
        System.out.println(a2); //5
    }
}
