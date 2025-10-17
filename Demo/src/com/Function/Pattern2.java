package com.Function;

public class Pattern2 {
    public static void main(String[] args) {
       
    }
    static void printPattern2(int n) {
        for (int i=1; i<=5; i++) {
        	//FOR EVERY ROW RUN THE COLUMN
            for (int j=1; j<=2*i-1; j++) {
            for (int k=1; k<=5-1+1; k--) {
                System.out.print("*"); 
            }
            //WHEN ONE ROW IS PRINTED WE NEED TO ADD ONE LINE
            System.out.println(); 
        }
    }
}
}
