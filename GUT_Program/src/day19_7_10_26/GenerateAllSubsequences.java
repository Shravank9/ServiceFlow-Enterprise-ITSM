package day19_7_10_26;

import java.util.Scanner;

public class GenerateAllSubsequences {

	public static void subsequence(String s, String result, int index) {

		if (index == s.length()) {
			System.out.print(result + " ");
			return;
		}

		// Don't take the character
		subsequence(s, result, index + 1);

		// Take the character
		subsequence(s, result + s.charAt(index), index + 1);
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the String:");
		String s = sc.next();

		subsequence(s, "", 0);
		sc.close();

	}

}
//Day - 19
//Java
//1. Generate all subsequences of a string.
//Example:
//Input:
//ABC
//Output:
//"",A,B,C,AB,AC,BC,ABC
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