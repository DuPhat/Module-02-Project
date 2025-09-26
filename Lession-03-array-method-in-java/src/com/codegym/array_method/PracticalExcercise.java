package com.codegym.array_method;

import java.util.Scanner;

/*
 * Viết một chương trình Java để làm việc với mảng số nguyên. Cụ thể:
 * 1. Nhập vào số phần tử của mảng (n).
 * 2. Nhập giá trị cho từng phần tử của mảng từ bàn phím.
 * 3. In ra toàn bộ mảng.
 * 4. Tìm phần tử lớn nhất và nhỏ nhất trong mảng.
 * 5. Tính tổng và giá trị trung bình của các phần tử.
 * 6. Đếm xem có bao nhiêu số chẵn và bao nhiêu số lẻ trong mảng.
 */

public class PracticalExcercise {
    private static final Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        // Question 1
        System.out.println("Please enter n: ");
        int n = scanner.nextInt();

        
        int[] numbers = new int[n];

        // Question 2
        numbers = inputArray(numbers);

        // Question 3
        outputArray(numbers);

        // Question 4
        findMaxAndMin(numbers);  

        // Question 5
        findSumAndAverage(numbers);

        // Question 6 Do it yourself
        countEvenOdd(numbers);

        scanner.close();
    }

    private static void countEvenOdd(int[] array) {
    int evenCount = 0;
    int oddCount = 0;

    for (int i = 0; i < array.length; i++) {
        if (array[i] % 2 == 0) {
            evenCount++;
        } else {
            oddCount++;
        }
    }

    System.out.println("\nNumber of even elements: " + evenCount);
    System.out.println("Number of odd elements: " + oddCount);
}
    
    private static void findSumAndAverage(int[] array) {
        int sum = 0;
        int average;

        for (int i = 0; i < array.length; i++) {
            sum += array[i];
        }

        average = sum / array.length;

        System.out.println("\nSum of array is: " + sum);
        System.out.println("Average of array is: " + average);
    }

    private static int[] bubbleSort(int arr[], int n) {
        int i, j, temp;
        boolean swapped;
        for (i = 0; i < n - i; i++) {
            swapped = false;
            for (j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Swap arr[j] and arr[j+1]
                    temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }

            // If no two elements were
            // swapped by inner loop, then break
            if (swapped == false)
                break; 
        }

        return arr;
    }
    
    private static void findMaxAndMin(int[] numbers) {
        numbers = bubbleSort(numbers, numbers.length);

        System.out.println("\nMin of array is: " + numbers[0]);
        System.out.println("Min of array is: " + numbers[numbers.length - 1]);

    }

    private static int[] inputArray (int[] array) {
        System.out.println("Please enter element of array: ");
        for ( int i = 0; i < array.length; i++) {
            System.out.println("array[" + i + "] =");
            array[i] = scanner.nextInt();
        }
        return array;
    }

    private static void outputArray(int[] array) {
        System.out.println("\n The array after initializing: ");
        for (int i = 0; i < array.length; i++) {
            System.out.println("array[" + i + "] = " + array[i] + "\n");
        }
    }

}
