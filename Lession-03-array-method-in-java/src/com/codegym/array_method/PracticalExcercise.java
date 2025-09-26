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
        System.out.println("Please enter n: ");
        int n = scanner.nextInt();

        int[] numbers = new int[n];
        numbers = inputArray(numbers);

        scanner.close();
    }

    private static int[] inputArray (int[] array) {

        return null;
    }


}
