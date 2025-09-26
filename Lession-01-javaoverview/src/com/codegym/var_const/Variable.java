package com.codegym.var_const;

public class Variable {
    int id;
    String name;
    float age; 
    
    public static void main(String[] args) {

        // default value
        Variable objA = new Variable();
        System.out.println(objA.id); //0
        System.out.println(objA.name); //null
        System.out.println(objA.age); //0.0f

        int a;
        a = 3;

        int b = 2;
        int c, d, e;
        int f = 5, g = 4;

        System.out.println(a);
        System.out.println(b);
        System.out.println(f);
        System.out.println(g);
    }
}
