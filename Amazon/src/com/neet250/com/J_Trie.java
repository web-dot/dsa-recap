package com.neet250.com;

class TrieNode{
	TrieNode[] children = new TrieNode[26];
	boolean isWord = false;
}

public class J_Trie {
	
	TrieNode root;
	
	public J_Trie() {
		root = new TrieNode();
	}
	
	public void insert(String word) {
		TrieNode current = root;
		for(char c : word.toCharArray()) {
			int index = c - 'a';
			if(current.children[index] == null) {
				current.children[index] = new TrieNode();
			}
			current = current.children[index];
		}
		current.isWord = true;
	}
	
	
	public boolean search(String word) {
		TrieNode current = root;
		
		for(char c: word.toCharArray()) {
			int index = c - 'a';
			if(current.children[index] == null) {
				return false;
			}
			current = current.children[index];
		}
		return current.isWord;
	}
	
	public boolean startsWith(String prefix) {
		TrieNode current = root;
		
		for(char c : prefix.toCharArray()) {
			int index = c - 'a';
			if(current.children[index] == null) {
				return false;
			}
			current = current.children[index];
		}
		return true;
	}

	public static void main(String[] args) {
		J_Trie obj = new J_Trie();
		String word = "cat";
		obj.insert(word);
	}

}
