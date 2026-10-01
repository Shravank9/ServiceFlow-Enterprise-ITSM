package day13_28_09_26;

import java.util.Scanner;

public class RemoveDuplicateCharacters {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the String:");
		String s = sc.next();

		for (int i = 0; i < s.length(); i++) {

			char c = s.charAt(i);
			boolean found = false;

			for (int j = 0; j < i; j++) {

				if (c == s.charAt(j)) {
					found = true;
					 break;
				}
			}
			if (!found) {
				System.out.print(c);
			}

		}

		sc.close();

	}

}
//2. Given a string, remove duplicate characters while maintaining order.
//Example:
//Input:
//str = "programming"
//Output:
//progamin