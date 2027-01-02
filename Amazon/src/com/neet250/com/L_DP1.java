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
	
	
	//house robber-2: LC-213
	public static int rob2(int[] nums) {
		if(nums.length == 1) return nums[0];
		if(nums.length == 2) return Math.max(nums[0], nums[1]);
		
		return Math.max(hr2Helper(nums, 0, nums.length-2), hr2Helper(nums, 1, nums.length-1));
	}
	
	// house robber-2 helper
	public static int hr2Helper(int[] nums, int start, int end) {
		int n = nums.length;
		
		int[] dp = new int[n-1];
		
		dp[0] = nums[start];
		dp[1] = Math.max(nums[start], nums[start+1]);
		
		for(int i=start + 2, j=2; i<=end; i++, j++) {
			dp[j] = Math.max(dp[j-1], dp[j-2] + nums[i]);
		}
		return dp[n-2];
	}
	
	// space optimise
	public static int hr2HelperSpaceOpt(int[] nums, int start, int end) {
		int prev1 = nums[start];
		int prev2 = Math.max(nums[start], nums[start+1]);
		int result = prev2;
		
		for(int i=start + 2; i<=end; i++) {
			result = Math.max(prev2, prev1 + nums[i]);
			
			prev1 = prev2;
			prev2 = result;
		}
		return result;
	}
	
	
	public static void main(String[] args) {
//		System.out.println(climbStairs(5));
		int[] nums = {2,3,2};
//		System.out.println(robSpaceOptimised(nums));
		System.out.println(rob2(nums));
	}

}
