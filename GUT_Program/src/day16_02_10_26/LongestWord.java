package day16_02_10_26;

import java.util.Scanner;

public class LongestWord {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the Sentence:");
		String s = sc.nextLine();

		String longestWord = "";
		String currentWord = "";

		for (int i = 0; i < s.length(); i++) {

			char c = s.charAt(i);

			if (Character.isLetter(c)) {
				currentWord += c;

			} else {

				if (longestWord.length() < currentWord.length()) {
					longestWord = currentWord;
				}

				currentWord = "";

			}

			if (longestWord.length() < currentWord.length()) {
				longestWord = currentWord;
			}

		}

		System.out.println(longestWord);

		sc.close();

	}

}
//Day - 16
//Java
//1. Given a sentence, find the longest word.
//Example:
//Input:
//str = "In Vcube, Java is simple"
//Output:
//Developer
//Constraint:
//Ignore punctuation & Symbols