package day9_22_09_26;

import java.util.Scanner;

public class MissingNumber {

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

		int sum = 0;
		for (int x : arr) {

			sum += x;

		}

		int n = arr.length + 1;

		int expectedSum = n * (n + 1) / 2;
		System.out.println("Missing number is the:" + (expectedSum - sum));

		sc.close();
	}

}
//2. Given an array containing numbers from 1 to n with one number missing, find the missing number.
//Example:
//Input:
//arr = [1, 2, 3, 5]
//Output:
//4
//Constraint:
//Time Complexity: O(n)