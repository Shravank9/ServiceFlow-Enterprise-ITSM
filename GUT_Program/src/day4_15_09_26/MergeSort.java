package day4_15_09_26;

import java.util.Arrays;
import java.util.Scanner;

public class MergeSort {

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

		mergesort(arr, 0, arr.length - 1);
		System.out.println(Arrays.toString(arr));

		sc.close();
	}

	public static void mergesort(int[] arr, int left, int right) {

		if (left < right) {
			int mid = (left + right) / 2;
			mergesort(arr, left, mid);
			mergesort(arr, mid + 1, right);
			merge(arr, left, mid, right);

		}
	}

	public static void merge(int[] arr, int left, int mid, int right) {

		int[] temp = new int[right - left + 1];

		int i = left;
		int j = mid + 1;
		int k = 0;

		while (i <= mid && j <= right) {

			if (arr[i] <= arr[j]) {
				temp[k] = arr[i];
				i++;
			} else {
				temp[k] = arr[j];
				j++;
			}

			k++;
		}

		while (i <= mid) {
			temp[k] = arr[i];
			i++;
			
			
			
			k++;
		}

		while (j <= right) {
			temp[k] = arr[j];
			j++;
			k++;
		}

		for (int x = 0; x < temp.length; x++) {
			arr[left + x] = temp[x];
		}
	}

}
