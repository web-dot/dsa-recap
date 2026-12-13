package com.dsa.array;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class ArrayMediumProblems {

	/**
	 * 53 - Given an integer array nums, find the 
	 * subarray with the largest sum, and return its sum.
	 * */
	
	public static int maxSubArray(int[] nums) {
        int result = nums[0];
        int currSum = 0;
        for(int n : nums) {
        	currSum = Math.max(currSum, 0);
        	currSum += n;
        	result = Math.max(result, currSum);
        }
        return result;
    }
	
	// two sum
	public static int[] twoSum(int[] arr, int target) {
		int sum = 0;
		int[] result = new int[2];
		for(int i=0; i<arr.length; i++) {
			for(int j=i; j<arr.length; j++) {
				sum = arr[i] + arr[j];
				if(sum == target) {
					result[0] = i;
					result[1] = j;
					return result;
				}
			}
		}
		int[] notFound = {-1, -1};
		return notFound;
	}
	
	public static int[] twoSumByMap(int[] arr, int target) {
		Map<Integer, Integer> map = new HashMap<>();
		for(int i=0; i<arr.length; i++) {
			int complement = target - arr[i];
			if(map.containsKey(complement)) {
				int [] result = new int[] {map.get(complement), i};
				return result;
			}
			map.put(arr[i], i);
		}
		return new int[]{};
	}
	
	public static void main(String[] args) {
		int[] nums = {2,11,15,7};
		System.out.println(Arrays.toString(twoSumByMap(nums, 9)));
	}
}
