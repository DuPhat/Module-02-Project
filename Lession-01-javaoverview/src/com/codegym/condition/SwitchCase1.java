package com.codegym.condition;

import java.util.Scanner;

public class SwitchCase1 {

    private final static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Enter your day: ");
        String day = scanner.nextLine();

         switch (day) {
            case "Monday": // day == "Monday"
                System.out.println("This is Monday");
                break;
            case "Tuesday": // day == "Tuesday"
                System.out.println("This is Tuesday");
                break;
            case "Wednesday": // day == "Wednesday"
                System.out.println("This is Wednesday");
                break;
            case "Thursday": // day == "Thursday"
                System.out.println("This is Thursday");
                break;
            case "Friday": // day == "Friday"
                System.out.println("This is Friday");
                break;
            case "Saturday": // day == "Saturday"
                System.out.println("This is Saturday");
                break;
            case "Sunday": // day == "Sunday"
                System.out.println("This is Sunday");
                break;
            default:
                System.out.println("Invalid day!");
                break;
        }
    }
}
