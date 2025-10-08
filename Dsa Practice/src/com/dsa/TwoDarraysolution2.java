package com.dsa;
import java.util.*;

//Print out the sum of the numbers in the second row of the "nums" array
public class TwoDarraysolution2 {
	public static void main(String args[]) {
		
		int[][] nums= {{1,4,9},{11,4,3},{2,2,3}};
		int sum=0;
		
		//sum of second row elements
		for(int j=0; j<nums[0].length; j++) {
			sum += nums[1][j];	//the second row nums[1] using the length of first row (nums[0].length)
			}
		
		System.out.println(" sum is : " + sum);
	}

}
