package day10_23_09_26;

import java.util.Scanner;

public class FindDuplicateNumber {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the size of an array");
		int size = sc.nextInt();

		if (size <= 2) {
			System.out.println("Array should contain at least 3 elements");
			sc.close();
			return;
		}

		int[] arr = new int[size];
		System.out.println("Enter the elements of the array:");

		int sum = 0;
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
			sum += arr[i];
		}

		int Actual = ((size - 1) * size / 2);
		System.out.println("duplicate:" + (sum-Actual));

		sc.close();

	}

}
//1. Given an array containing n+1 integers where each integer is between 1 and n, find the duplicate number.
//Example:
//Input:
//arr = [1, 3, 4, 2, 2]
//Output:
//2
//Constraint:
//Do not modify the array
//Time Complexity: O(n)
