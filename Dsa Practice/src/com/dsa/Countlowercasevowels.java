package com.dsa;

import java.util.Scanner;

public class Countlowercasevowels {
	public static void main (String[]args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter a string:");
		String input = scanner.nextLine();
	
		
		int count = Countlowercasevowels(input);
		System.out.println("Number of lower case vowels in the string: " + count);
		scanner.close();
	}

    public static int Countlowercasevowels(String input) {
    	int vowelcount = 0;
    	String vowels = "aeiou";
    	input = input.toLowerCase();
    
    	for (int i=0; i<input.length(); i++) {
    	if (vowels.contains(Character.toString(input.charAt(i)))) ;
    	    vowelcount++;	
  }

        return vowelcount;
    }
   }










