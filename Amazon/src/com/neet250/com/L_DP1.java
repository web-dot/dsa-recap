package com.neet250.com;

public class L_DP1 {

	
	// climbing stairs - LC 70
	public static int climbStairsRecursive(int n) {		
		//we are treating `n` as remaining no. of steps rather than the destination
		if(n == 0) return 1;
		if(n < 0) return 0;
		return climbStairsRecursive(n - 1) + climbStairsRecursive(n - 2);
	}
	
	public static int climbStairs(int n) {
		int one = 1;
		int two = 1;
		for(int i=0; i<n-1; i++) {
			int temp = one;
			one = one + two;
			two = temp;
		}
		return one;
	}
	
	// house robber1 - LC 198
	
	// recursive solution
	public static int robRecursive(int[] nums) {
		return robHelper(nums, nums.length-1);
	}
	
	public static int robHelper(int[] nums, int i) {
		
		if(i == 0) return nums[0];
		if(i < 0) return 0;
		
		int robCurrent = nums[i] + robHelper(nums, i-2);
		int skipCurrent = robHelper(nums, i-1);
		
		return Math.max(skipCurrent, robCurrent);
	}
	
	
	// using Tabulation DP
	public static int rob(int[] nums) {
		int n = nums.length;
		if(n == 1)return nums[0];
		int[] dp = new int[n];
		dp[0] = nums[0];
		dp[1] = Math.max(nums[0], nums[1]);

		for(int i=2; i<n; i++) {
			dp[i] = Math.max(dp[i-2] + nums[i], dp[i-1]);
		}
		return dp[n-1];
	}
	
	// space optimized
	public static int robSpaceOptimised(int[] nums) {
		int n = nums.length;
		if(n==1) return nums[0];
		
		int prev1 = nums[0];
		int prev2 = Math.max(nums[0], nums[1]);
		int result = prev2;
		
		for(int i=2; i<n; i++) {
			result = Math.max(prev1 + nums[i], prev2);
			prev1 = prev2;
			prev2 = result;
		}
		return result;
	}
	
	public static void main(String[] args) {
//		System.out.println(climbStairs(5));
		int[] nums = {2,7,9,3,1};
		System.out.println(robSpaceOptimised(nums));
	}

}
