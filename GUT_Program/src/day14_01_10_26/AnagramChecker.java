package day14_01_10_26;

import java.util.Scanner;

public class AnagramChecker {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the string 1:");
		String s = sc.next();

		System.out.println("Enter the String 2:");
		String s2 = sc.next();

		if (s.length() != s2.length()) {
			System.out.println(false);
			sc.close();
			return;
		}

//		int count = 0;
//		int count1 = 0;
//
//		boolean[] visited = new boolean[s.length()];
//		for (int i = 0; i < s.length(); i++) {
//			count++;
//
//			for (int j = 0; j < s2.length(); j++) {
//				if (s.charAt(i) == s2.charAt(j) && !visited[j]) {
//					count1++;
//					visited[j] = true;
//					break;
//
//				}
//
//			}
//
//		}
//
//		if (count == count1) {
//			System.out.println(true);
//		} else {
//			System.out.println(false);
//		}

		int[] freq = new int[256];

		for (int i = 0; i < s.length(); i++) {
			freq[s.charAt(i)]++;
		}
		for (int i = 0; i < s2.length(); i++) {
			freq[s2.charAt(i)]--;
		}

		boolean isAnagram = true;

		for (int i = 0; i < freq.length; i++) {

			if (freq[i] != 0) {
				isAnagram = false;
				break;
			}
		}

		System.out.println(isAnagram);

		sc.close();

	}

}
//Java
//1. Given two strings, determine whether they are anagrams.
//Example:
//Input:
//str1 = "listen"
//str2 = "silent"
//Output:
//true
//Constraint:
//Ignore character order
//
//2. Given a string and a character, count its occurrences.
//Example:
//Input:
//str = "banana"
//ch = 'a'
//Output:
//3
//Constraint:
//Time Complexity: O(n)