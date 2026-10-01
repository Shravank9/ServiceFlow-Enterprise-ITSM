package day9_22_09_26;

import java.util.Arrays;
import java.util.Scanner;

public class Missing_number {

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

		int newlength = 1;
		for (int i = 1; i < arr.length; i++) {
			if (arr[i] != arr[i - 1]) {
				newlength++;

			}
		}

		int[] arr1 = new int[newlength];
		arr1[0] = arr[0];
		for (int i = 1, j = 1; i < arr.length; i++) {
			if (arr[i] != arr[i - 1]) {
				arr1[j++] = arr[i];
			}
		}

		System.out.println("new arry length is:" + (newlength));
		Arrays.sort(arr1);
		System.out.println("new array is :" + Arrays.toString(arr1));
		sc.close();
	}

}
