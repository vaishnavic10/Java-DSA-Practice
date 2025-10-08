package com.dsa;
//Recursion

public class Tillingproblem {
	public static int Tilingproblem(int n) {
		//base case
		if (n == 0 || n == 1) {
			return 1;
		}
		//kaam
		//vertical choice
		int fnm1 = Tilingproblem(n-1);
		
		//horizontal choice
		int fnm2 = Tilingproblem(n-2);
		
		int totalways= fnm1+fnm2;
		return totalways;	
	}
	public static void main (String args[]) {
		System.out.println(Tilingproblem(3)); // when we put 4 insted of 3 the output will be 5
	}

}
