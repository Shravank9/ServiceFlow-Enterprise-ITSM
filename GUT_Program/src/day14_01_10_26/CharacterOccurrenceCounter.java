package day14_01_10_26;

import java.util.Scanner;

public class CharacterOccurrenceCounter {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the string:");
		String s = sc.next();

		System.out.println("Enter the Character:");
		char c = sc.next().charAt(0);

		int count = 0;
		for (int i = 0; i < s.length(); i++) {

			if (c == s.charAt(i)) {
				count++;
			}

		}
		System.out.println(count);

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