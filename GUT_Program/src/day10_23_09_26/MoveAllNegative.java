package day10_23_09_26;

import java.util.Arrays;
import java.util.Scanner;

public class MoveAllNegative {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of an array");
		int size = sc.nextInt();

		if (size < 1) {
			System.out.println("Array elemnts should contain atleast 1 ");
			sc.close();
			return;
		}

		int[] arr = new int[size];
		System.out.println("Enter the elements of the array:");

		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}

		int j = 0;
		for (int i = 0; i < arr.length; i++) {
			if ((arr[i] < 0)) {
				int temp = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;

				j++;
			}
		}
		System.out.println(Arrays.toString(arr));

		sc.close();
	}

}
//2. Given an array of integers, move all negative numbers to the beginning of the array.
//Example:
//Input:
//arr = [1, -2, 3, -4, 5, -6]
//Output:
//[-2, -4, -6, 1, 3, 5]
//Constraint:
//Time Complexity: O(n)