package day3_11_09_2026;

import java.util.Scanner;

public class FindThirdElementarray {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the size of an array");
		int size = sc.nextInt();

		if (size <= 2) {
			System.out.println("Array elemnts should contain atleast 3 ");
			sc.close();
			return;
		}

		int[] arr = new int[size];
		System.out.println("Enter the elements of the array:");

		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}

		Integer firslar = null;
		Integer seclar = null;
		Integer thirdlar = null;

		for (int i = 0; i < arr.length; i++) {

			if (firslar == null ||arr[i] > firslar ) {
				thirdlar = seclar;
				seclar = firslar;
				firslar = arr[i];
			} else if (arr[i] < firslar && (seclar == null || arr[i] > seclar) ) {
				seclar = arr[i];
			} else if (arr[i] < firslar && arr[i] < seclar && (thirdlar == null || arr[i] > thirdlar)) {
				thirdlar = arr[i];
			}
		}

		if (thirdlar == null) {
			System.out.println("Third largest element does not exist");
		} else {

			System.out.println("Third Largest Elemnt:" + thirdlar);

		}
		sc.close();

	}

}
//2. Given an array of integers, find the third largest distinct element.
//Example:
//Input:
//arr = [10, 20, 4, 45, 99]
//Output:
//20
//Constraint:
//Do not sort the array
//Time Complexity: O(n)
