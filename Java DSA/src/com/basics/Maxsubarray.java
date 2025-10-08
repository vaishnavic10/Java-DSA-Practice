package com.basics;
import java.util.*;

public class Maxsubarray {
	public static void Maxsubarraysum(int numbers[]) {
		int currsum = 0;
		int Maxsum = Integer.MIN_VALUE;
		
		
		for (int i=0; i<numbers.length; i++) {   //loop1
			int start=i;
			
		for (int j=i; j<numbers.length; j++) {   //loop2
			int end=j;
			currsum =0;		
		for (int k=0; k<end; k++) {    //loop3		
	//there are three loops hence time complexity is O(n^3)...big O of n cube
					currsum += numbers[k];
				}
				System.out.println(currsum);
				if (Maxsum < currsum) {
					Maxsum=currsum;
				}
			}
		}
					System.out.println("Maxsum = " + Maxsum);	
		
	}
	public static void main(String args[]) {
	int numbers[]= {2,4,6,8,10};
	Maxsubarraysum(numbers);

	}
}
