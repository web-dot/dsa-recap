package com.amazon.problems;

import java.util.Arrays;

public class BinarySearchOnAnswer {

	/**
	 * Claude AI problem - Find the smallest whole number X such
	 * that X * X >= 20
	 * */
	// brute force
	
	public static void productIsTwenty(int target) {
		int answer;
		for(int i=0; i<target; i++) {
			if(i*i>=target) {
				answer = i;
				System.out.println("the smallest whole num is = " + answer);
				break;
			}
		}
	}
	
	public static void productIsTwentyBSOA(int target) {
		int low = 1;
		int high = target;
		int ans = high;
		
		// 1 2 3 4 5 6 7 8 9 10
		while(low < high) {
			int mid = low + (high - low) / 2;
			long sq = (long)mid * mid;
			if(sq >= target) {
				ans = mid;
				high = mid;
			}else {
				low = mid + 1;
			}
		}
		System.out.println(ans);
	}
	
	/**
	 * You have packages with weights [7, 2, 5, 10, 8]. They must ship in this exact 
	 * order (no rearranging). You have 2 days to ship them all — each day you load
	 *  some number of consecutive packages onto a ship, up to the ship's weight
	 *   capacity, and every package must go out within the 2 days.
	 *  Find the minimum ship capacity needed.
	 * */
	
	public static void shipWithinDays(int[] packages, int maxDays) {
		int lowCapacity = 0;
		int highCapacity = 0;
		int ans = 0;
		for(int w : packages) {
			lowCapacity = Math.max(w, lowCapacity);
		}
		for(int w : packages) {
			highCapacity += w;
		}
		
		while (lowCapacity < highCapacity) {
			int midCapacity = lowCapacity + (highCapacity - lowCapacity) / 2;
			
			if(feasible1(packages, midCapacity, maxDays)) {
				ans = midCapacity;
				highCapacity = midCapacity;
			}else {
				lowCapacity = midCapacity + 1;
			}
			
			
		}
		System.out.println(ans);
	}
	
	// correct
	public static boolean feasible1(int[] packages, int capacity, int maxDays) {
		int days = 1; 			// always using at least day 1
		int currentLoad = 0; 	// load for the day
		for (int i = 0; i < packages.length; i++) {
			if(currentLoad + packages[i] > capacity) {				
				days++;  		// start a new day
				currentLoad = 0;
			}
			currentLoad += packages[i];
		}
		return days <= maxDays;
	}
	
	/**
	 * Koko Eating Bananas
		Koko has piles of bananas: [3, 6, 7, 11]. She has 8 hours to eat all of them.
		Each hour, she picks one pile and eats up to K bananas from it (her eating speed). If the pile has fewer than K bananas left, she eats what's there and finishes that pile early — 
		the leftover hour isn't used on another pile, it's just spent.
		Find the minimum integer eating speed K such that she can finish all the piles within 8 hours.
	 * */
	public static int minEatingSpeed(int[] piles, int h) {
		int low = 1;
		int high = 0;
		
		for(int x : piles) {
			high = Math.max(x, high);
		}
		
		while(low < high) {
			int mid = low + (high - low) / 2;
			
			if(feasible2(piles, mid, h)) {
				high = mid;
			}else {
				low = mid + 1;
			}
		}
		return low;
	}
	
	
	public static boolean feasible2(int[] piles, int mid, int h) {
		int hrs = 0;
		for(int i=0; i<piles.length; i++) {
			hrs += (piles[i] + mid - 1) / mid;
		}
		boolean b = hrs <= h;
		System.out.println("mid= " + mid + " hrs= " + hrs + " feasible= " + b);
		return b;
	}
	
	public static void main(String[] args) {
//		productIsTwenty(10000000);
//		productIsTwentyBSOA(10000000);
		
		int[] nums = {7, 2, 5, 10, 8};
//		shipWithinDays(nums, 2);
		
		int[] nums2 = {30,11,23,4,20};
		System.out.println(minEatingSpeed(nums2, 5));;
		
		
	}

}
