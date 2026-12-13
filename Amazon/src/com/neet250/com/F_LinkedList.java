package com.neet250.com;

class Node{
	int data;
	Node next;
	public Node() {}
	public Node(int data) {
		this.data = data;
	}
}



public class F_LinkedList {

	
	// reverse LL
	public static Node reverseLL(Node head) {
		Node current = head;
		Node prev = null;
		Node next = null;
		while(current != null) {
			next = current.next;
			current.next = prev;
			prev = current;
			current = next;
		}
		head = prev;
		return head;
	}
	
	
	// merge two LL
	public static Node mergeTwoLists(Node list1, Node list2) {

	    Node dummy = new Node();
	    Node current = dummy;

	    while (list1 != null && list2 != null) {

	        if (list1.data <= list2.data) {
	            current.next = list1;
	            list1 = list1.next;
	        } else {
	            current.next = list2;
	            list2 = list2.next;
	        }

	        current = current.next;
	    }

	    if (list1 != null)
	        current.next = list1;
	    else
	        current.next = list2;

	    return dummy.next;
	}
	
	// detect cycle in LL
	public static boolean hasCycle(Node head) {
		Node slow = head;
		Node fast = head;
		while(fast != null && fast.next != null) {
			slow = slow.next;
			fast = fast.next.next;
			if(slow == fast) {
				return true;
			}
		}
		return false;		
	}
	
	// reorder LL
	public static void reorderList(Node head) {
		Node slow = head;
		Node fast = head;
		while(fast != null && fast.next != null) {
			slow = slow.next;
			fast = fast.next.next;
		}

		Node current = slow.next;
		slow.next = null;
		
		Node prev = null;
		Node next = null;
		while(current != null) {
			next = current.next;
			current.next = prev;
			prev = current;
			current = next;
		}
		current = prev;
		Node first = head;
		while(current != null) {
			Node temp1 = first.next;
			Node temp2 = current.next;
			
			first.next = current;
			current.next = temp1;
			
			first = temp1;
			current = temp2;
		}
	}
	
	// remove nth node from end of list
	public static Node removeNthNodeFromEnd(Node head, int n) {
		Node dummy = new Node();
		dummy.next = head;
		Node left = dummy;
		Node right = head;
		while(n > 0 && right != null) {
			right = right.next;
			n = n - 1;
		}
		while(right != null) {
			left = left.next;
			right = right.next;
		}
		left.next = left.next.next;
		return dummy.next;
	} 
	
	public static void main(String[] args) {
		
		Node n1 = new Node(1);
		Node n2 = new Node(2);
		Node n3 = new Node(3);
		Node n4 = new Node(4);
		Node n5 = new Node(5);
		
		n1.next = n2;
		n2.next = n3;
		n3.next = n4;
		n4.next = n5;
	 
		Node head = removeNthNodeFromEnd(n1, 2);
		
		Node current = head;
		
		while(current != null) {
			System.out.println(current.data);
			current = current.next;
		}
		
		
		
	}
}
