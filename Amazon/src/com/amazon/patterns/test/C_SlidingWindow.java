package com.amazon.patterns.test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class C_SlidingWindow {
	/**
	 * 	
	 * A. SW on int array
	 * 		2.max sum of distinct subarray
	 * 		3.max avg subarray				// same as 2 only divide by k
	 * 		4.best time to buy and sell stock
	 * 		5.min size subarray 
	 * B. SW on String
	 * 		1.find anagrams in string
	 * 		2.permutations in string
	 * 		3.largest substring without reapeating characters
	 * 		4.largest reapeating char replacement
	 * 		5.contains duplicate
	 * */
	

	//max sum distinct subarray
	public static long findMax(int[] nums, int k) {
		int sum = 0;
		int maxSum = 0;
		
		// first window
		for(int i=0; i<k; i++) {
			sum = sum + nums[i];
		}
		maxSum = sum;
		
		// sliding window
		for(int i=k; i<nums.length; i++) {
			int going = nums[i-k];
			int coming = nums[i];
			sum = sum - going + coming;
			maxSum = Math.max(maxSum, sum);
		}
		return maxSum;
	}
	
	// max sum distinct subarray - map is just used to check size
	public static long maxSubarrayUsingMap(int[] nums, int k) {
		
		Map<Integer, Integer> map = new HashMap<>();
		
		long sum = 0;
		long maxSum = 0;
		
		for(int i=0; i<k; i++) {
			sum = sum + nums[i];
			map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
		}
		
		if(map.size() == k) {
			maxSum = sum;
		}
		
		// sliding window
		for(int i=k; i<nums.length; i++) {
			int going = nums[i-k];
			int coming = nums[i];
			sum = sum - going + coming;
			
			// adding, removing from map so could check check size
			map.put(nums[i], map.getOrDefault(nums[i], 0)+ 1);
			map.put(going, map.get(going) - 1);
			if(map.get(going) == 0) {
				map.remove(going);
			}
			
			// checking size
			if(map.size() == k) {
				// setting max-sum if map's size == k
				maxSum = Math.max(maxSum, sum);
			}
		}
		return maxSum;
	}
	
	
	// find anagrams
	public static List<Integer> findAnagrams(String s, String p){
		List<Integer> result = new ArrayList<>();
		if(s.length() < p.length()) return result;
		
		int[] pcount = new int[26];
		int[] window = new int[26];
		
		for(int i=0; i<p.length(); i++) {
			pcount[p.charAt(i) - 'a']++;
		}
		
		int k = p.length();
		
		// first window - adding initial chars in window[] from s
		for(int i=0; i<k; i++) {
			window[s.charAt(i) - 'a']++;
		}
		
		if(Arrays.equals(pcount, window)) {
			result.add(0);
		}
		
		/**
		 * sliding window - adding next char, removing previous 
		 * char in window[] from s, i.e sliding the window on s
		 * */
		for(int i=k; i<s.length(); i++) {
			window[s.charAt(i) - 'a']++;
			window[s.charAt(i-k) - 'a']--;
			if(Arrays.equals(pcount, window)) {
				result.add(i-k+1);
			}
		}
		
		return result;
	}
	
	// permutations in string
	public static boolean checkInclusion(String search, String main) {
		
		if(main.length() < search.length()) return false;
		
		int[] pcount = new int[26];
		int[] window = new int[26];
		
		for(int i=0; i<search.length(); i++) {
			pcount[search.charAt(i)-'a']++;
		}
		
		int k=search.length();
		
		// first window
		for(int i=0; i<k; i++) {
			window[main.charAt(i) - 'a']++;
		}
		if(Arrays.equals(pcount, window)) return true; 
		
//		System.out.println(Arrays.toString(pcount));
//		System.out.println(Arrays.toString(window));
		// sliding window
		for(int i=k; i<main.length(); i++) {
			//adding
			window[main.charAt(i) - 'a']++;
			// removing
			window[main.charAt(i-k)-'a']--;			
			if(Arrays.equals(pcount, window)) return true;
		}
		return false;
	}
	
	public static void test(String main, String search) {
		
		
		int[] pcount = new int[26];
		int[] window = new int[26];
		
		for(int i=0; i<search.length(); i++) {
			pcount[search.charAt(i) - 'a']++;
		}
		
		int k = search.length();
		//"bcadebac", "abc"
		// first window
		for(int i=0; i<k; i++) {
			window[main.charAt(i) - 'a']++;
		}
		if(Arrays.equals(pcount, window))System.out.println(0);
		
		// sliding window
		for(int i=k; i<main.length(); i++) {
			window[main.charAt(i)-'a']++;
			window[main.charAt(i-k)-'a']--;
			if(Arrays.equals(pcount, window)) System.out.println(i-k+1);
		}
	}
	
	// two strings anagrams
	public static void checkAnagrams(String s1, String s2) {
		int[] p1 = new int[26];
		int[] p2 = new int[26];
		
		for(int i=0; i<s1.length(); i++) {
			p1[s1.charAt(i) - 'a']++;
		}
		
		for(int i=0; i<s2.length(); i++) {
			p2[s2.charAt(i)-'a']++;
		}
		if(Arrays.equals(p1, p2))
			System.out.println("true");
		else
			System.out.println("false");
	}
	
	// longest substring without repeating chars // abcabcbb
	public static int longestSubstring(String s) {
		Set<Character> set = new HashSet<>();
		int left=0;
		int maxLen = 0;
		for(int right=0; right<s.length(); right++) {
//			System.out.print(s.charAt(right));
			while(set.contains(s.charAt(right))) {
//				System.out.println(" left=" + left);
//				System.out.println(" charatleft=" + s.charAt(left));
				set.remove(s.charAt(left));
				left++;
//				System.out.println(" inwile: " + set);
			}
			set.add(s.charAt(right));
//			System.out.println(" " +set);
			maxLen = Math.max(maxLen, right-left+1);
			System.out.println(maxLen + ":" + right + ":" + left);
		}
		return maxLen;
	}
	
	public static void main(String[] args) {
//		int[] nums = {2,4,3,5,1,6};
//		System.out.println(findMax(nums, 3));
//		System.out.println(maxSubarrayUsingMap(nums, 3));
//		System.out.println(findAnagrams("cbaebabacd", "abc"));
//		System.out.println(checkInclusion("abc", "mafbcacop"));
		System.out.println(longestSubstring("dbcec"));
	}
	
	
}
