package com.basics;
import java.util.*;

public class Elseif {
	public static void main(String args[]) {
		int age = 8;
		
		if (age >= 18) {
		System.out.println("adult");
		
	}   else if ( age>=14 && age < 18) {
		System.out.println("teeneger");	
		
	}   else {
	    System.out.println("child");
	}
}
}

