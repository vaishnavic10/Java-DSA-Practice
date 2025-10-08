package com.Function;

import java.util.Scanner;

public class Function{
	
	public static void name(String name) {
		System.out.println("Enter my name : ");
		System.out.println(name);
		
	}
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		String name=scanner.next();
		Function.name(name);
		
	}
}