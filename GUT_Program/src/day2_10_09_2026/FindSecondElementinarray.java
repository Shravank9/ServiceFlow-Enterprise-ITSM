package day2_10_09_2026;

import java.util.Scanner;

public class FindSecondElementinarray {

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

		int firslar = arr[0];
		int seclar = Integer.MIN_VALUE;

		for (int i = 0; i < arr.length; i++) {

			if (arr[i] > firslar) {
				seclar = firslar;
				firslar = arr[i];
			} else if (arr[i] < firslar && arr[i] > seclar) {
				seclar = arr[i];
			}
		}

		if (seclar == Integer.MIN_VALUE) {
		    System.out.println("Second largest element does not exist");
		} else {
		    System.out.println("Second largest element: " + seclar);
		}
		
		sc.close();
	}

}
//2. Given an array of integers, find the second largest element.
//Example:
//Input:
//arr = [12, 45, 67, 23, 89, 54]
//Output:
//67
//Constraint:
//Do not sort the array
//Time Complexity: O(n)