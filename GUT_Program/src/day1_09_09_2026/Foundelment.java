package day1_09_09_2026;

import java.util.Scanner;

public class Foundelment {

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

		System.out.println("Enter the target element:");
		int target = sc.nextInt();

		int low = 0;
		int high = arr.length - 1;
		boolean found = false;

		while (low <= high) {
			int mid = (low + high) / 2;

			if (arr[mid] == target) {
				System.out.println(mid);
				found = true;
				break;
			} else if (arr[mid] < target) {
				low = mid + 1;
			} else {
				high = mid - 1;
			}

			low++;

		}
		if (!found) {
			System.out.println("Target not found");
		}

		sc.close();
	}

}
//2. Given a sorted array of integers and a target value, find the index of the target element.
//If the target element is not present, return -1.
//Example:
//Input:
//arr = [10, 20, 30, 40, 50, 60]
//target = 40
//Output:
//3
//Constraint:
//Array is sorted
//Use Binary Search
//Time Complexity: O(log n