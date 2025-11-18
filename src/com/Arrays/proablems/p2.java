package com.Arrays.proablems;

import java.util.HashSet;

// containsDuplicate - 217

/*
Given an integer array nums, return true if any 
value appears at least twice in the array, and 
return false if every element is distinct.

Example 1:

Input: nums = [1,2,3,1]

Output: true

Explanation:

The element 1 occurs at the indices 0 and 3.

Example 2:

Input: nums = [1,2,3,4]

Output: false

Explanation:

All elements are distinct.

Example 3:

Input: nums = [1,1,1,3,3,4,3,2,4,2]

Output: true

*/
public class p2 {

	// BruteForce Approach {time complexcity it takes o(n^2)}

	/*
	public static boolean containsDuplicate(int[] nums) {

		for (int i = 0; i < nums.length; i++) {
			for (int j = 1 + 1; j < nums.length; j++) {
				if (nums[i] == nums[j]) {
					return true;
				}
			}
		}
		return false;
	}
	*/
	
	//optimal approach - o(n)
	public static boolean containsDuplicate(int[] nums) {

		//create a Hshset
		HashSet<Integer> set = new HashSet<>();
		
		//iterate through the Array
		for(int i=0;i<nums.length;i++) {
			
			if(set.contains(nums[i])) {
				return true;
			}else {
				set.add(nums[i]);
			}
		}
		return false;
	}
	public static void main(String[] args) {

		int[] nums = { 1, 2, 3, 1 };
		System.out.println(containsDuplicate(nums));

	}

}
