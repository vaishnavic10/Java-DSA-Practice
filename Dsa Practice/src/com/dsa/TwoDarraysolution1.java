package com.dsa;

import java.util.*;
//print the number of 7's that are in 2D array
public class TwoDarraysolution1 {
	public static void main(String args[]) {
		int [][] array = {{4,7,8},{8,8,7}};
		
		int countof7 = 0;
		//i=row, j=column 
            for(int i=0; i<array.length; i++) { //outer loop
			for(int j=0; j<array[0].length; j++) { //inner loop
				if(array [i][j] == 7) { //inside inner loop it checks if current element(array[i][j]) is 7	
					countof7++;	
				}
			}
		}
		System.out.println(" count of 7 is : " + countof7);
	}

}
