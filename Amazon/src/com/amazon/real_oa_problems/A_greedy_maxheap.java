package com.amazon.real_oa_problems;

import java.util.Collections;
import java.util.PriorityQueue;




public class A_greedy_maxheap {

	/**
	 * march 2026
	 * maximum revenue from suppliers
	 * */
	public static long getMaxRevenue(int[] supplierStock, int orders) {
		long totalRevenue = 0;
		PriorityQueue<Integer> pQueue = new PriorityQueue<>(Collections.reverseOrder());
		for(int stock : supplierStock) {
			pQueue.offer(stock);
		}
		while(orders > 0) {
			int stock = pQueue.poll();
			totalRevenue = totalRevenue + stock;
			if(stock > 1) {
				pQueue.offer(stock-1);
			}
			orders--;
		}
		return totalRevenue;
	}
	
	
	// methos to run tests
	public static void test(String name, int[] stock, int orders, long expected) {
		long actual = getMaxRevenue(stock, orders);
		String status = actual == expected ? "pass" : "fail";
		System.out.printf("%-20s %-8s Expected=%d Actual=%d%n", name, status, expected, actual);
	}
	
	
	
	
	
	public static void main(String[] args) {
		test("Single", new int[] {1}, 1, 1);
		test("case1", new int[] {3,5}, 6, 19);
		test("case2", new int[] {2,8,4}, 4, 26);
		test("case3", new int[] {1,1}, 2, 2);
	}

}
