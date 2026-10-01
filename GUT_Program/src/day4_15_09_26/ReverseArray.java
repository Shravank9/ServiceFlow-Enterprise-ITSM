package day4_15_09_26;

import java.util.Arrays;
import java.util.Scanner;

public class ReverseArray {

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

		int right = arr.length - 1;
		int left = 0;

		while (left < right) {
			int temp = arr[left];
			arr[left] = arr[right];
			arr[right] = temp;
			left++;
			right--;
		}
		System.out.println(Arrays.toString(arr));

		sc.close();
	}

}
// Given an array of integers, reverse the array without using another array.
//Example:
//Input:
//arr = [1, 2, 3, 4, 5]
//Output:
//[5, 4, 3, 2, 1]
//Constraint:
//Use Two Pointer Approach
//Space Complexity: O(1)