package com.dsa;

public class DoubleLL {

		public class Node {
			int data;
			Node next;
			Node prev;
			
			public Node (int data) {
			this.data = data;
			this.next = null;
			this.prev = null;
		}
	}
	       public static Node head;
	       public static Node tail;
	       public static int size;
	       
	       //constructor
	       public DoubleLL() {
	    	   head=null;
	    	   tail=null;
	    	   size=0;
	       }
	       
	       //add
	       public void addFirst (int data) {
	    	   Node newNode = new Node(data);
	    	   if (head == null) {
	    	   head = tail = newNode;
	    	   
	       } else {
	       newNode.next = head;
	       head.prev = newNode;
	       head = newNode;

          }
	    	   size++;
	       }
	       
	      //print
	       public void print() {
	    	   Node temp = head;
	    	   while(temp != null) {
	    		   System.out.print(temp.data + "<-->");
	    	   }
	    	   System.out.println("null");
	       }
	       
	       //remove
	       public static void main (String args[]) {
	    	   DoubleLL dll = new DoubleLL();
	    	   dll.addFirst(3);
	    	   dll.addFirst(2);
	    	   dll.addFirst(1);
	    	   
	    	   dll.print();
	    	   System.out.println("Size: " + dll.size);

	       }  
	       }



