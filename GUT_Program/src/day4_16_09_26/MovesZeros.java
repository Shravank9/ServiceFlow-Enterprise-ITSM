package day4_16_09_26;

import java.util.Arrays;
import java.util.Scanner;

public class MovesZeros {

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

//		int j=0;
//		for(int i=0;i<arr.length;i++) {
//			
//			if(arr[i]!=0) {
//				int temp=arr[i];
//				arr[i]=arr[j];
//				arr[j]=temp;
//				j++;
//			}
//		}
//		
//		System.out.println(Arrays.toString(arr));

		int[] result = new int[arr.length];
		int j = 0;

		for (int i = 0; i < arr.length; i++) {

			if (arr[i] != 0) {
				result[j++] = arr[i];

			}
		}

		while (j < arr.length) {
			result[j++] = 0;
		}
		System.out.println(Arrays.toString(result));

		sc.close();
	}

}
//2. Given an array, move all zeros to the end while maintaining the order of non-zero elements.
//Example:
//Input:
//arr = [0, 1, 0, 3, 12]
//Output:
//[1, 3, 12, 0, 0]
//Constraint:
//In-place solution preferred
//Time Complexity: O(n)