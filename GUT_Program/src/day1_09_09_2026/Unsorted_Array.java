package day1_09_09_2026;

import java.util.Arrays;
import java.util.Scanner;

public class Unsorted_Array {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the size of an array");
		int size = sc.nextInt();

		if (size < 1) {
			System.out.println("Array elemnts should be atleast 1");
			sc.close();
			return;

		}

		int[] arr = new int[size];
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}

		int temp = 0;
		for (int i = 0; i < arr.length - 1; i++) {
			for (int j = 0; j < arr.length - 1 - i; j++) {
				if (arr[j] > arr[j + 1]) {
					temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
				}
			}
		}

		System.out.println(Arrays.toString(arr));

		sc.close();

	}

}
//Day-1
//
//JAVA
//1. Given an unsorted array of integers, sort the array in ascending 
//order using the Bubble Sort algorithm.
//Example:
//Input:
//arr = [5, 3, 8, 4, 2]
//Output:
//[2, 3, 4, 5, 8]
//Constraint:
//Use Bubble Sort
//Do not use built-in sort methods
