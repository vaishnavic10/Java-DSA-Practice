package com.Function;

import java.util.Scanner;

public class Function2 {
	public static void main(String[] args) {
	int ans =sum2();
	System.out.println(ans);
		
	}
     static int sum2() {
    Scanner in=new Scanner(System.in);
    
    System.out.println("Enter Number 1:");
    int num1=in.nextInt();
    
    System.out.println("Enter Number 2:");
    int num2=in.nextInt();
    
    int num =num1+num2;
    return num;
    
    
        
    
    		
     }
}
