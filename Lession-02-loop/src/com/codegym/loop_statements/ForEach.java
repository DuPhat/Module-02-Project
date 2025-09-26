package com.codegym.loop_statements;

public class ForEach {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 9};
        
        for (int element: arr){
            System.out.println("element = " + element);
        }
    }
}
