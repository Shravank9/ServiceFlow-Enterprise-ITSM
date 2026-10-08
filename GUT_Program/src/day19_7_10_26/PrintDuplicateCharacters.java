package day19_7_10_26;

import java.util.Scanner;

public class PrintDuplicateCharacters {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the String:");
		String name = sc.next();

		boolean found[] = new boolean[256];

		for (int i = 0; i < name.length(); i++) {
			char c = name.charAt(i);
			for (int j = 0; j < name.length(); j++) {
				if (c == name.charAt(j) && i != j && !found[c]) {
					System.out.println(c);
					found[c] = true;
					break;
				}

			}
		}

		sc.close();

	}

}
//
//2. Given a string, print all duplicate characters.
//Example:
//Input:
//str = "programming"
//Output:
//r
//g
//m
//Constraint:
//Print each duplicate once