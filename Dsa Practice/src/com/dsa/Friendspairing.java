package com.dsa;

public class Friendspairing {
	public static int Friendspairing(int n) { 
		if (n == 1 || n == 2) {
			return n;
		//choice
		//single
		//int fnm1 = Friendspairing(n-1);
		//pair
		//int fnm2 = Friendspairing(n-2);
		//int pairways = (n-1) * fnm2;
		
		//totalways
		//int totalways = fnm1 + pairways;
		//return totalways;
		}	
		return Friendspairing(n-1) + (n-1) * Friendspairing(n-2);
	}
	
		public static void main (String args[]) {
			//Friendspairing(3);
			System.out.println(Friendspairing(3));
		}
}


