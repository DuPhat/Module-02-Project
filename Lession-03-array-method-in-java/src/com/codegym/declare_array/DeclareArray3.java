package com.codegym.declare_array;

public class DeclareArray3 {
    public static void main(String[] args) {
       // Declaretion 2:
       int[] intArray = {15, 20, 35, 30};
       for (int i = 0; i < intArray.length; i++) {
        System.out.println("a[" + i + "] = " + intArray[i] + "\n");
       }

       System.out.println();

       double[] myList = { 1.9, 2.9, 3.4, 3.5};
       for (int i = 0; i < myList.length; i++) {
        System.out.println("a[" + i +"] = " + myList[i] + "\n");
       }

       System.out.println();

       // ForEach:
       double[] myArray2 = {1.9, 2.9, 3.4, 3.5};
       for (double item: myArray2) {
        System.out.println(item + "\n");
       }
    }
    public static int sum(int a, int b) {
        return a + b;
    }
}
