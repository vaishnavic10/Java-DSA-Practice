package com.basics;
import java.util.*;

public class Bubblesort1 {
	public static void bubblesortdescinding(int arr[]) { //METHOD=bubblesortdescinding
		for (int turn=0; turn<arr.length-1; turn++) { //iterates through each element in array except the last one
			for (int j=0; j<arr.length-1-turn; j++) { //compares adjacent elements stating from the beginning of unsorted part 
				if(arr[j]<arr[j+1]) { //swap condition-if current element is < the next element
					
					//swap operation
					int temp = arr[j]; //temp is used to hold the value of arr[j]
					arr[j] = arr[j+1]; //arr[j] assigned the value of arr[j+1]
					arr[j+1] = temp; //arr[j+1] assigned the value stored in temp	
				}
			}
		}
	}
     public static void printarr(int arr[]) {
	      for(int i=0; i<arr.length; i++) {
		    System.out.print(arr[i]+" ");
	}
	          System.out.println();
}
         public static void main (String args[]) {
	           int arr[]= {3,6,2,1,8,7,4,5,3,1};
	           bubblesortdescinding(arr);
	           printarr(arr);
      }
    }
    
    
    
    