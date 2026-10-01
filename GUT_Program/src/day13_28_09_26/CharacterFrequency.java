package day13_28_09_26;


import java.util.Scanner;

public class CharacterFrequency {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String :");
		String s = sc.next();

		int[] freq = new int[256];

		for (int i = 0; i < s.length(); i++) {
		    freq[s.charAt(i)]++;
		}

		for (int i = 0; i < s.length(); i++) {
		    char c = s.charAt(i);

		    if (freq[c] != 0) {
		        System.out.println(c + " -> " + freq[c]);
		        freq[c] = 0;
		    }
		}
		
		sc.close();
		

	}

}
//Day - 13
//
//Java
//1. Given a string, find the frequency of every character.
//Example:
//Input:
//str = "banana"
//Output:
//b = 1
//a = 3
//n = 2