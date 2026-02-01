package com.itbulls.jumelik;

import java.util.Arrays;
import java.util.Scanner;

public class FindMaxInt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Please, enter integer numbers separated by space: ");

        String input = sc.nextLine();
        String[] parts = input.split(" ");
        int[] intArray = new int[parts.length];

        for (int i = 0; i < parts.length; i++) {
            intArray[i] = Integer.parseInt(parts[i]);
        }

        System.out.println("*** Initial Array ***");
        System.out.println(Arrays.toString(intArray));

        int maxInt = findMaxIntInArray(intArray);

        System.out.println("*** Max number in array ***");
        System.out.println(maxInt);
    }

    public static int findMaxIntInArray(int[] intArray) {
        int max = intArray[0];

        for (int i = 1; i < intArray.length; i++) {
            if (intArray[i] > max) {
                max = intArray[i];
            }
        }

        return max;
    }
}
