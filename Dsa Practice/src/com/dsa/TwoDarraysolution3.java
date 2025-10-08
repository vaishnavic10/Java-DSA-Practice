package com.dsa;
import java.util.*;

public class TwoDarraysolution3 {
	//program to find the transpose of matrix
	//transpose is the process of swapping the rows to columns.for 2x3 matrix
	
	public static void main(String args[]) {
		int row=2 ; int column=3;
		int[][] matrix= { {2,3,7},{5,6,7} };
	

	//display original matrix
	printMatrix(matrix);
	
	//transpose the matrix
	int [][] transpose = new int [column][row];
	for(int i=0; i<row; i++) {
	for(int j=0; j<column; j++) {
		transpose[j][i]=matrix[i][j];	
	}
	}
	printMatrix(transpose);
}
	public static void printMatrix(int [][] matrix) {
		System.out.println("the matrix is: ");
		for(int i=0; i<matrix.length; i++) {
		for(int j=0; j<matrix[0].length; j++) {
			System.out.print(matrix[i][j] + " ");
		}
		System.out.println();
		}
	}
}
	
	