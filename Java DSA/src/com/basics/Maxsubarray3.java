package com.basics;
//kadanes algorithm
import java.util.*;

public class Maxsubarray3 {
	
		public static void kadanes(int numbers[]) {
			int ms=Integer.MIN_VALUE;   //INITIALISE MAX SUM TO HANDLE ALL -VE CASE
			int cs=0;                   //INITIALISE CURRENT SUM
			
			for (int i=0; i<numbers.length; i++) {
				int start=i;
	
				//TIME COMPLEXITY OF KADANES ALGORITHM O(n)
				
				 cs+=numbers[i];       //ADD CURRENT ELEMENT TO CURRENT SUM
				if (cs>ms) {
					
					ms=cs;            //UPDATE MS IF CS IS GREATER
				}	
			if (cs<0) {  //IF THE CS BECOMES -VE THEN THE CURRENT SUBARRAY SUM IS LESS THAN 0 
				         //AND THEN IT IS CONSIDERED AS 0
				cs=0;                //RESET CS TO 0 IF IT BECOMES NEGATIVE
				
				cs= Math.max(cs, ms);
				
			}
			}
				System.out.println("our Max subarray sum is : " + ms);
				
		}	
		
		public static void main (String args[]) {
			int numbers[]= {-2,-3,4,-1,-2,1,5,-3}; //OUTPUT=THE SUBARRAY (4,-1,-2,1,5) 
			                                       //HAS THE LARGEST SUM 7
			
		     kadanes(numbers);	//CALL KADANES METHOD WITH THE ARRAY
		}
	}



		
