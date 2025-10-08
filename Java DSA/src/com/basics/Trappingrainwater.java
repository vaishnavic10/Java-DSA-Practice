package com.basics;

import java.util.*;

public class Trappingrainwater {
	public static int Trappedrainwater(int height[]) {
		
            int n = height.length;
            //int[] leftMax = new int[n];
            //int[] rightMax = new int[n];

		
		//calculate left max boundry-array		
		int leftMax[]= new int [n]; // TIMECOMPLEXITY O(n)
		leftMax[0]=height[0];
		for (int i=1; i<n; i++) {
		leftMax[i]=Math.max (height[i], leftMax[i-1]);
		
	}

	
	    //calculate right max boundry-array
	   int rightMax[] = new int[n];
	    rightMax[n-1] = height[n-1];
	        for (int i=n-2; i>=0; i--) {
          rightMax[i]=Math.max (height[i], rightMax[i+1]);
	     }
	     
	     int trappedwater=0;

	        //loop
	     
	        for (int i=0; i<n; i++) {
	        	
	        //water level = min(leftmax bound, rightmax bound)
	        	int waterlevel= Math.min (leftmax[i], rightmax[i]);
		
			//trappedwater = water level - height[i]
			trappedwater += waterlevel - height[i];
	        }
	        
	        return trappedwater;

	}
		public static void main (String args[]) {
			
			int height[]= {4, 2, 0, 6, 3, 2, 5} ;
			System.out.println("the total amount of trappedrainwater is " + Trappedrainwater(height));
		}
	}


