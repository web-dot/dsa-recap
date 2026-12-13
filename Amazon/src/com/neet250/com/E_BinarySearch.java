package com.neet250.com;

public class E_BinarySearch {

	// find min in rotated sorted array
	public static int findMin(int[] nums) {
		int low = 0;
		int high = nums.length - 1;
		while (low < high) {
			int mid = low + (high - low) / 2;
			if (nums[mid] > nums[high]) {
				low = mid+1;
			} else {
 				high = mid;
			}
		}
		return nums[low];
	}
	
	// find item in rotated array (return index)
	public static int search(int[] nums, int target) {
		int low = 0;
		int high = nums.length - 1;
		//4,5,6,7,0,1,2
		while (low <= high) {
			int mid = low + (high - low) / 2;
			if (nums[mid] == target) {
				return mid;
			}
			if (nums[low] <= nums[mid]) {
				if (target >= nums[low] && target <= nums[mid]) {
					high = mid - 1;
				} else {
					low = mid + 1;
				}
			}else {
				if(target >= nums[mid] && target <= nums[high]) {
					low = mid + 1;
				}else {
					high = mid - 1;
				}
			}

		}
		return -1;
	}
	
	public static void main(String[] args) {
		int[] nums = {4,5,6,7,0,1,2};
//		System.out.println(findMin(nums));
		int[] nums2 = {4,5,6,7,0,1,2};
		System.out.println(search(nums2, 0));
	}

}
