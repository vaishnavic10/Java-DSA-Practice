package com.Demo;

import java.util.Scanner;

abstract class Shape{
	int num1;
	int num2;
	
	
	abstract void compute_Area();
}

class rectangle extends Shape{
     
	@Override
	void compute_Area() {
	  Scanner scanner=new Scanner(System.in);
	    int length=scanner.nextInt();
	    int breadth=scanner.nextInt();
		System.out.println("area of rectangle : "+length*breadth);
	}
	
}

public class DynamicBandingAssinment4 {
	public static void main(String[] args) {
		rectangle rectangle=new rectangle();
		rectangle.compute_Area();
		
	}

}
