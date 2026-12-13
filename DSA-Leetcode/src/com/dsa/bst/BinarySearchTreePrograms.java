package com.dsa.bst;

public class BinarySearchTreePrograms {

	class Node{
		int data;
		Node left, right;
		
		Node(int data){
			this.data = data;
		}
	}
	
	class BinarySearchTree{
		
		public Node insert(Node root, int key) {
			if(root == null) {
				return new Node(key);
			}
			if(key<root.data) {
				root.left = insert(root.left, key);
			}else if(key>root.data) {
				root.right = insert(root.right, key);
			}
			return root;
		}
		
		public Node delete(Node root, int key) {
			if(root == null) {
				return null;
			}
			if(key < root.data) {
				root.left = delete(root.left, key);
			}
			else if(key > root.data) {
				root.right = delete(root.right, key);
			}else {
				if(root.left == null) {
					return root.right;
				}
				if(root.right == null) {
					return root.left;
				}
				Node successor = findMin(root.right);
				root.data = successor.data;
				root.right = delete(root.right, successor.data);
			}
			return root;
		}
		
		public Node findMin(Node root){
			while(root.left != null) {
				root = root.left;
			}
			return root;
		}
		
		
	}
	
	public static void inorder(Node root) {
		if(root == null) return;
		
		inorder(root.left);
		System.out.println(root.data + " ");
		inorder(root.right);
	}
	
	public static void preorder(Node root) {
		if(root == null) return;
		
		System.out.println(root.data + " ");
		preorder(root.left);
		preorder(root.right);
	}
	
	public static void postorder(Node root) {
		if(root == null) return;
		
		postorder(root.left);
		postorder(root.right);
		System.out.println(root.data + " ");
	}
	
	public static void main(String[] args) {
		
	}
}
