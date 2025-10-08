package com.basics;
import java.util.*;
//prefix array sum

public class Maxsubarray2 {
	public static void Maxsubarraysum(int numbers[]) {
		int currsum = 0;
		int Maxsum = Integer.MIN_VALUE;
		int prefix[]= new int [numbers.length];
		
		
		prefix[0]=numbers[0];
		//calculate prefix array
		for (int i=1; i<prefix.length; i++) {
		
		prefix[i]=prefix[i-1]+numbers[i];
		}
		for (int i=0; i<numbers.length; i++) { //loop1
			int start=i;
		for(int j=0; j<numbers.length; j++) { //loop2
			int end=j;
			//there are two loops hence time complexity is O(n^2)
			
			currsum = start == 0 ? prefix[end] : prefix[end]-prefix[start-1];
		
			System.out.println(currsum);
			if(Maxsum<currsum) {
				Maxsum = currsum;	
		}
		}	
		}
		System.out.println("max sum = " + Maxsum );	
	}
	public static void main (String args[]) {
		int numbers[]= {1,-2,6,-1,3};
		Maxsubarraysum(numbers);	
	}
}

