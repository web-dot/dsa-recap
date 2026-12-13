package com.dsa.string;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class StringProblems {

	
	//151 - Given an input string s, reverse the order of the words
	public static String reverseWords(String s) {
        String[] arr = s.split(" ");
		StringBuilder sb = new StringBuilder();
		for(int i=arr.length-1; i>=0; i--) {
			if(!arr[i].isEmpty()) {				
				sb.append(arr[i]);
				sb.append(" ");
			}
		}
		return sb.toString().trim();
    }
	
	// longest substring without repeating characters
	public static String longestNonRepeatingSub(String str) {
		int start=0;
		int end=0;
		int maxLength=0;
		int currentStart=0;
		Map<Character, Integer> map = new HashMap<>();
		for(int i=0; i<str.length(); i++) {
			char c = str.charAt(i);
			if(map.containsKey(c) && 
					map.get(c)>=currentStart) {
				currentStart = map.get(c)+1;
			}
			map.put(c, i);
			if(i-currentStart>maxLength) {
				maxLength = i-currentStart;
				start=currentStart;
				end=i;
			}
		}
		return str.substring(start, end+1);
	}
	
	// leetocode 32 longest valid parenthesis
	public static int findLongestLength(String str) {
		Stack<Character> stack = new Stack<>();
		int count = 0;
		for(char c : str.toCharArray()) {
			if(c == '(') {
				stack.push(c);
			}
			if(c == ')') {
				stack.pop();
				count = count+2;
			}
		}
		return count;
	}
	
	public static void main(String[] args) {
		System.out.print(longestNonRepeatingSub("abba"));
//		System.out.print("that");
	}
}
