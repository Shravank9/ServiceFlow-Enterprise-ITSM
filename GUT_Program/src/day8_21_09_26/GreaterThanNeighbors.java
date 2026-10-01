package day8_21_09_26;

import java.util.Scanner;

public class GreaterThanNeighbors {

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

		boolean element = false;
		for (int i = 1; i < arr.length - 1; i++) {

			if (arr[i - 1] < arr[i] && arr[i] > arr[i + 1]) {
				System.out.print(arr[i] + " ");
				element = true;
			}

		}

		if (!element) {
			System.out.println("No elments are there in this arrray");
		}

		sc.close();

	}

}
//Day - 8
//
//Java
//1. Find an element that is greater than its neighbors.
//Example:
//Input:
//arr = [1, 3, 20, 4, 1, 0]
//Output:
//20