package com.basics;
import java.util.Arrays;

public class Spiralmatrix {
	public static void printspiral(int matrix[][]) { //method = printspiral(int matrix[][])
		
		int startrow=0;
		int startcol=0;
		int endrow=matrix.length-1;
		int endcol=matrix[0].length-1;
		
//the method uses while loop to continue traversing the matrix until it	has reached the innermost
//layer. inside the loop 4 for loops handle the traversal in different directions
		while (startrow <= endrow && startcol <= endcol) {
			
			//TOP
//iterates through col from startcol to endcol at the current startrow
			for(int j=startcol; j<=endcol; j++) {
				System.out.print(matrix[startrow][j]+" ");
			}
			//RIGHT
			for(int i=startrow+1; i<=endrow; i++) {
				System.out.print(matrix[i][endcol]+" ");
			}
			//BOTTOM
			for(int j=endcol-1; j>=startcol; j--) {
				if(startrow == endrow) {
					break;
				}
				System.out.print(matrix[endrow][j]+" ");
            }
			//LEFT
			for(int i=endrow-1; i>=startrow+1; i--) {
				if(startcol == endcol) {
					break;
				}
				System.out.print(matrix[i][startcol]+" ");
			}
//boundries are adjusted by incrementing and decrementing to move to the next layer of the matrix			
			startcol++; 
			startrow++;
			endcol--;
			endrow--;	
		}
			System.out.println();
	}
//initialises 2D array with integers representing simple matrix	
	    public static void main(String[]args) {
	    	int matrix[][]= {{1, 2, 3, 4},
	    			         {5, 6, 7, 8},
	    			         {9, 10, 11, 12},
	    			         {13, 14, 15, 16}};
	    	printspiral(matrix); // calls the printspiral method as the argument
	    	}			         
	    }

//{startRow <= endRow}---ensures that there are still rows to be traversed. As long as the starting row
//index is less than or equal to the ending row index, it means there are rows between these indices
//that contain unvisited elements.

//{startCol <= endCol}---ensures that there are still columns to be traversed within the current row 
//range. If the starting column index is less than or equal to the ending column index, it indicates
//that there are columns within this range that haven't been visited.



