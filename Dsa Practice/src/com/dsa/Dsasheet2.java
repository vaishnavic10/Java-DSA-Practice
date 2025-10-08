package com.dsa;
import java.util.*;

public class Dsasheet2 {
	public static void reverse(int[] numbers) {
		int first=0;
		int last=numbers.length-1;
		
		while(first<last) {
		
		//swap
		int temp = numbers[first];
		numbers[first]=numbers[last];
		numbers[last]= temp;
		
		first++;
		last--;
	}
	}

		public static void main(String[]args) {
			int numbers[]= {1,2,3};
			reverse(numbers);
			
			//print an array
			for(int i=0; i<numbers.length; i++) {
				System.out.print(numbers[i]+" ");
			}
		System.out.println();	
		
}
}
	


