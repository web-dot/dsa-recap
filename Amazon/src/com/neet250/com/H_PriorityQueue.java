package com.neet250.com;

import java.util.Collections;
import java.util.PriorityQueue;

class MedianFinder {
	PriorityQueue<Integer> maxHeap = new PriorityQueue<Integer>(Collections.reverseOrder());
	PriorityQueue<Integer> minHeap = new PriorityQueue<Integer>();

	public MedianFinder() {

	}

	public void addNum(int num) {

		if (maxHeap.isEmpty() || num <= maxHeap.peek()) {
			maxHeap.offer(num);
		} else {
			minHeap.offer(num);
		}

		if (maxHeap.size() > minHeap.size() + 1) {
			int maxHeapMax = maxHeap.poll();
			minHeap.offer(maxHeapMax);
		}
		if (minHeap.size() > maxHeap.size() + 1) {
			int minHeapMin = minHeap.poll();
			maxHeap.offer(minHeapMin);
		}
	}

	public double findMedian() {
		double median = -1;
		if ((maxHeap.size() + minHeap.size()) % 2 == 0) {
			median = (maxHeap.peek() + minHeap.peek()) / 2.0;
		} else if (maxHeap.size() > minHeap.size()) {
			median = maxHeap.peek();
		} else if (maxHeap.size() < minHeap.size()) {
			median = minHeap.peek();
		}
		return median;
	}
}



public class H_PriorityQueue {

	
	// Last stone weight
	public static int lastStoneWeight(int[] stones) {
		PriorityQueue<Integer> pq = new PriorityQueue<Integer>(Collections.reverseOrder());
		for(int stone : stones) {
			pq.offer(stone);
		}
		
		while(pq.size() > 1) {
			int stone1 = pq.poll();
			int stone2 = pq.poll();
			if(stone2 < stone1) {
				stone1 = stone1 - stone2;
				pq.offer(stone1);
			}
		}
		
		return pq.isEmpty() ?  0 : pq.peek();
	}
	
	//Kth largest element in array
	public static int findKthLargest(int[] nums, int k) {
		PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
		for(int num : nums) {
			pq.offer(num);
		}
		
		for(int i=0; i<k-1; i++) {
			pq.poll();
		}
		return pq.poll();
	}
	
	public static void main(String[] args) {
//		MedianFinder medianFinder = new MedianFinder();
//		medianFinder.addNum(1);
//		medianFinder.addNum(2);
//		System.out.println(medianFinder.findMedian());
		
//		int[] nums = {1,4,9,7,11};
//		int[] nums2 = {2,2};
//		System.out.println(lastStoneWeight(nums2));
		
		int[] nums = {3,2,1,5,6,4};
		// 6 5 4 3 2 1
		System.out.println(findKthLargest(nums, 2)); 
		
	}

}
