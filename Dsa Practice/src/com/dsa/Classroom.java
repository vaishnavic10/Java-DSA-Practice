package com.dsa;
import java.util.LinkedList;

public class Classroom {
	
		public static void main(String args[]) {
			//create-we can create only objects in linked list, we can't use int, boolean insted we can use integer, Float, Character
		LinkedList<Integer> ll = new LinkedList<>();
		
		//add
		ll.addLast(1);
		ll.addLast(2);
		ll.addFirst(0);
		//0-1-2
		System.out.println(ll);
		//remove
		ll.removeLast();
		ll.removeFirst();
		System.out.println(ll);
			
		}
	}



