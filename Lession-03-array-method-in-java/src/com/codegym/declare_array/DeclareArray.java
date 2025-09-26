package com.codegym.declare_array;

public class DeclareArray {
    int id;
    String name;
    public static void main(String[] args) {
        int[] a = new int[3];
        // a[0] = 1;
        // a[1] = 2;
        // a[3] = 3;
        System.out.println(a[0]);

        DeclareArray da = new DeclareArray();;
        System.out.println(da.id);
        System.out.println(da.name);
    }
}
