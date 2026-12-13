package com.amazon.problems;

public class DynamicProgramming {

	// 3. Given an integer array, return largest sum of non-adjacent numbers
		public static int nonAdjLargestSum(int[] nums) {
			if(nums.length == 0) {
				return 0;
			}
			if(nums.length == 1) {
				return nums[0];
			}
			int[] dp = new int[nums.length];
			dp[0] = nums[0];
			dp[1] = Math.max(nums[0], nums[1]);
			for(int i=2; i<nums.length; i++) {
				int option1 = nums[i] + dp[i-2];
				int option2 = dp[i-1];
				dp[i] = Math.max(option1, option2);
			}
			return dp[dp.length-1];
		}
	
	
	public static void main(String[] args) {
		int[] nums = {2,1,4,3};
		System.out.println(nonAdjLargestSum(nums));
		
	}

}
