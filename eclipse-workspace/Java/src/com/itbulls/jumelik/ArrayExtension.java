package com.itbulls.jumelik;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class ArrayExtension {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Please, enter length of initial array: ");
		int baseArrayLength = sc.nextInt();
		int[] arr = generateRandomArray(baseArrayLength);
		int[] extendedArray = extendArray(arr);
		System.out.println("*** Initial array ***");
		System.out.println(Arrays.toString(arr));
		System.out.println("*** Extended array ***");
		System.out.println(Arrays.toString(extendedArray));
	}

	
	public static int[] extendArray(int[] arr) {
		int extended = arr.length *2; 
		int[] extendedArray = Arrays.copyOf(arr, extended);
		
		for(int i =  extended; i<extended; i++) {
			extendedArray[i] = arr[i-arr.length] * 2;			
		}
		return extendedArray;
		

	}

	public static int[] generateRandomArray(int amountOfElements) {
		Random r = new Random();
		int[] randomArray = new int[amountOfElements];

		// Fill the array with random values
		for (int i = 0; i < amountOfElements; i++) {
		randomArray[i] = r.nextInt(100) + 1; // Generates a random value between 0.0 and 1.0
		}
		return randomArray;


	
	}

}

