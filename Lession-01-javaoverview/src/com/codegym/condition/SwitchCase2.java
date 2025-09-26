package com.codegym.condition;

import java.util.Scanner;

public class SwitchCase2 {
    private final static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        
        System.out.print("Enter your month: ");
        String month = scanner.nextLine();

        switch (month) {
            case "January": // month == "January"
            case "February": // month == "February"
            case "March": // month == "March"
                System.out.println("This is a quarter 1");
                break;
            case "April": // month == "April"
            case "May": // month == "May"
            case "June": // month == "June"
                System.out.println("This is a quarter 2");
                break;
            case "July": // month == "July"
            case "August": // month == "August"
            case "September": // month == "September"
                System.out.println("This is a quarter 3");
                break;
            case "October": // month == "October"
            case "November": // month == "November"
            case "December": // month == "December"
            default:
                System.out.println("Invalid month!");
                break;
        }
    }
}
