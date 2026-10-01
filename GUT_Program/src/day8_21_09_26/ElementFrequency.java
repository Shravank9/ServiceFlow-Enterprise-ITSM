package day8_21_09_26;

import java.util.Scanner;

public class ElementFrequency {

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
		boolean[] visited = new boolean[arr.length];

		for (int i = 0; i < arr.length; i++) {
			
			if (visited[i]) {
				continue;
			}
			
			int count = 0;
			for (int j = 0; j < arr.length; j++) {
				if (arr[i] == arr[j]) {
					count++;
					visited[j]=true;

				}
			}
			System.out.println(arr[i] + "->" + count);
		}

		sc.close();
	}

}
//2. Given an array of integers, find the frequency of each element.
//Example:
//Input:
//arr = [1, 2, 2, 3, 1, 4, 2]
//Output:
//1 -> 2
//2 -> 3
//3 -> 1
//4 -> 1 