package day2_10_09_2026;

import java.util.Arrays;
import java.util.Scanner;

public class SelectionSort {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the size of an array");
		int size = sc.nextInt();

		if (size <= 1) {
			System.out.println("Array elemnts should contain atleast 2 ");
			sc.close();
			return;
		}

		int[] arr = new int[size];
		System.out.println("Enter the elements of the array:");

		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}

		for (int i = 0; i < arr.length-1; i++) {
			int minindex = i;
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[j] < arr[minindex]) {
					minindex = j;
				}
			}

			int temp = arr[i];
			arr[i] = arr[minindex];
			arr[minindex] = temp;
		}

		System.out.println("Sorted array:");
		System.out.println(Arrays.toString(arr));

		sc.close();
	}

}
//Day - 2
//JAVA
//1. Given an unsorted array of integers, sort the array in 
//ascending order using the Selection Sort algorithm.
//Example:
//Input:
//arr = [64, 25, 12, 22, 11]
//Output:
//[11, 12, 22, 25, 64]
//Constraint:
//Use Selection Sort
//Do not use Collections.sort() or Arrays.sort()
