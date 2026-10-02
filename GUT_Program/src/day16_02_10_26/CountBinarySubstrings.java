package day16_02_10_26;

import java.util.Scanner;

public class CountBinarySubstrings {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the Binary String:");
		String s = sc.next();

		int previousGroupCount = 0;
		int currentGroupCount = 1;
		int count = 0;

		for (int i = 1; i < s.length(); i++) {

			char c = s.charAt(i - 1);
			if (c == s.charAt(i)) {
				currentGroupCount++;

			} else {
				count += Math.min(currentGroupCount, previousGroupCount);
				previousGroupCount = currentGroupCount;
				currentGroupCount = 1;
			}
		}

		count = count + Math.min(previousGroupCount, currentGroupCount);
		System.out.println(count);

		sc.close();

	}

}
//2. Count substrings having equal consecutive 0s and 1s. All 0s are 
//grouped together and all 1s are grouped together 
//Example:
//Input:
//00110011
//Output:
//6
