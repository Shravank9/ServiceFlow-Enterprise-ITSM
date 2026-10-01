package day11_24_09_26;

import java.util.Scanner;

public class FindPatternOccurrences {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String of text");
		String text = sc.nextLine();

		System.out.println("Enter the String of the pattern check");
		String pattern = sc.nextLine();

		for (int i = 0; i <= text.length() - pattern.length(); i++) {

			boolean found = true;
			for (int j = 0; j < pattern.length(); j++) {

				if (text.charAt(i + j) == pattern.charAt(j)) {
					found = true;
					continue;
				} else {
					found = false;
					break;
				}
			}
			if (found) {
				System.out.print(i + " ");
			}
		}

		sc.close();

	}

}

//Java
//1. Find all occurrences of a pattern in a text.
//Example:
//Input:
//text = "AABAACAADAABAABA"
//pattern = "AABA"
//Output:
//[0,9,12]