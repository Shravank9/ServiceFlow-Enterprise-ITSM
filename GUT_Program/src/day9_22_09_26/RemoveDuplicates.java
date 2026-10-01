package day9_22_09_26;

import java.util.Scanner;

public class RemoveDuplicates {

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

		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}


		int left = 0;
		int right = 1;

		while (right < arr.length) {

			if (arr[left] != arr[right]) {
				left++;
				arr[left] = arr[right];
			}

			right++;
		}

		int length = left + 1;

		System.out.println("Array after removing duplicates:");

		for (int i = 0; i < length; i++) {
			System.out.print(arr[i] + " ");
		}

		System.out.println("\nLength = " + length);
		sc.close();

	}

}
//Java
//1. Given a sorted array, remove duplicates and return the new length.
//Example:
//Input:
//arr = [1, 1, 2, 2, 3, 4, 4]
//Output:
//[1, 2, 3, 4]
//Length = 4
//Constraint:
//Use Two Pointer Approach
//Time Complexity: O(n)