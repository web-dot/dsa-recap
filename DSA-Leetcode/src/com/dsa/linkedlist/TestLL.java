package com.dsa.linkedlist;

class Node{
	int data;
	Node next;
	
	public Node(int data) {
		this.data = data;
	}
}



class LinkedList{
	Node head = null;
	
	public Node add(int data) {
		Node newNode = new Node(data);
		newNode.next = head;
		head = newNode;
		return head;
	}
	
	public void print(Node h1) {
		Node curr = h1;
		while(curr != null) {
			System.out.println(curr.data);
			curr = curr.next;
		}
	}
}

public class TestLL {
	
	public static Node reverseList(Node head) {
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

	public static void main(String[] args) {
		LinkedList list = new LinkedList();
		
		list.add(10);
		list.add(20);
		Node head_new = list.add(30);
		
		list.print(head_new);
		head_new = reverseList(head_new);
		System.out.println();
		list.print(head_new);
		
	}

}
