package com.Arrays.proablems;


import java.util.Arrays;
import java.util.HashMap;

//TwoSum - 1

public class p1 {
	/*
	 * 1. Two Sum Given an array of integers nums and an integer target, return
	 * indices of the two numbers such that they add up to target. You may assume
	 * that each input would have exactly one solution, and you may not use the same
	 * element twice.
	 * 
	 * You can return the answer in any order.
	 * 
	 * Example 1:
	 * 
	 * Input: nums = [2,7,11,15], target = 9 Output: [0,1] Explanation: Because
	 * nums[0] + nums[1] == 9, we return [0, 1]. Example 2:
	 * 
	 * Input: nums = [3,2,4], target = 6 Output: [1,2] Example 3:
	 * 
	 * Input: nums = [3,3], target = 6 Output: [0,1]
	 */

	//what comes to my mind when i start solving 1st time
	
//	public static void twoSum(int[] nums, int target) {
//
//		for (int i = 0; i <nums.length; i++) {
//			int val = 0;
//			
//			if (nums[i] < target) {
//				val = target-nums[i];
//			}
//			
//			for(int j=0;j<nums.length;j++) {
//				if(nums[j] == val) {
//					System.out.println(i+","+j);
//					break;
//				}
//			}
//			
//		}
//	}
	
	//bruteforce approach {time complecity -> o(n^2)}
	/*
	public static int[] twoSum(int[] nums, int target) {
	    for (int i = 0; i < nums.length; i++) {
	        for (int j = i + 1; j < nums.length; j++) {
	            if (nums[i] + nums[j] == target) {
	                return new int[]{i, j};
	            }
	        }
	    }
	    return new int[]{}; // no solution
	}
	*/
	
	//optimal solution
	public static int[] twoSum(int[] nums,int target) {
		
		//Create the map
		HashMap<Integer,Integer> map = new HashMap<>();
		
		//iterate over the Array
		for(int i=0;i<nums.length;i++) {
			
			//create a compliment/remender
			int compliment = target - nums[i];
			
			if(map.containsKey(compliment)) {
				return new int[]{map.get(compliment),i};
			}else {
				map.put(nums[i], i);
			}
		}
		//if no solution exits
		return new int[] {};
	}


	public static void main(String[] args) {
		int[] nums = { 1, 7, 2, 11 };
		int[] result = twoSum(nums,9);
//		twoSum(nums, 9);
		System.out.println(Arrays.toString(result));
	}

}

