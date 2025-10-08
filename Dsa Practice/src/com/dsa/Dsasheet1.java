package com.dsa;
import java.util.Arrays;

public class Dsasheet1 {
	//to find the minimum element in the array
	public static int minfinder(int num[],int size) {
		int min = Integer.MAX_VALUE;
		for (int i=0; i<size; i++) {
			if(num[i]<min) {
			min=num[i];
		}	 
		}
	return min;
}
		//to find the maximum element in the array
   public static int maxfinder(int num[],int size) {
	   int max = Integer.MIN_VALUE;
	   for(int i=0; i<size; i++) {
		   if(num[i]>max) {
		   max=num[i];   
	   }   
	   }
    return max;
}
     public static void main(String[]args) {
    	 int num[]= {4,9,6,5,2,3};
    	 int size = num.length;
    	 
    	 System.out.println("Minimum element is:" + minfinder(num, size));
    	 System.out.println("Maximum element is:" + maxfinder(num, size));
    	 
     }
     }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
   
