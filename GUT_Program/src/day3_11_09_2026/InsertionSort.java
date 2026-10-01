package day3_11_09_2026;

import java.util.Arrays;
import java.util.Scanner;

public class InsertionSort {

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
		
		for(int i=1;i<arr.length;i++) {
			
			int key=arr[i];
			int j=i-1;
			
			while(j>=0 && arr[j]>key) {
				arr[j+1]=arr[j];
				j--;
				
			}
			arr[j+1]=key;
			
			
		}
		
		System.out.println(Arrays.toString(arr));
		
		
		
		
		
		
		
		
		
		
		
		sc.close();

	}

}
//Java
//1. Given an array of integers, sort the array using Insertion Sort.
//Example:
//Input:
//arr = [12, 11, 13, 5, 6]
//Output:
//[5, 6, 11, 12, 13]
