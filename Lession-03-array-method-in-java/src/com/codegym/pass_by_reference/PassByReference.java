package com.codegym.pass_by_reference;

public class PassByReference {
    public static void main(String[] args) {
        Student sA = new Student(1,"Tý");
        Student sB = sA;
        System.out.println(sA); // {id : 1, name: "Tý"}
        System.out.println(sB); // {id : 1, name: "Tý"}
        

        sA.name = "Tèo";
        System.out.println(sA); // {id : 1, name: "Tèo"}
        System.out.println(sB); // {id : 1, name: "Tèo"}
    }
}
