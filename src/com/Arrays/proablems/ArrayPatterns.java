package com.Arrays.proablems;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ArrayPatterns {
	
	//PATTERN 1: TWO POINTERS

	//1.Remove duplicates from sorted array. input:-[1,1,2,2,3] ,output:- 3(length), array → [1,2,3]
	//2.Move all zeros to end. Input:-[0,1,0,3,12], output:-[1,3,12,0,0]
	// Q1 Starter
	int removeDuplicates(int[] arr) {
	    int i = 0;
	    for (int j = 1; j < arr.length; j++) {
	        if (arr[j] != arr[i]) {
	            arr[++i] = arr[j];
	        }
	    }
	    return i + 1;
	}

	//PATTERN 2: SLIDING WINDOW
    //1.Max sum of k consecutive elements. input :- arr = [1,4,2,10,2,3,1,0,20],k=4 output :-24
	int maxSum(int[] arr, int k) {
	    int sum = 0;
	    for (int i = 0; i < k; i++) sum += arr[i];
	    int max = sum;
	    for (int i = k; i < arr.length; i++) {
	        sum = sum - arr[i-k] + arr[i];
	        max = Math.max(max, sum);
	    }
	    return max;
	}

	//PATTERN 3: PREFIX SUM (1D)

   //1.Count subarrays with sum = k. Input:- [1,1,1], k=2 output:-2
	int subarraySum(int[] arr, int k) {
	    Map<Integer, Integer> map = new HashMap<>();
	    map.put(0, 1);
	    int sum = 0, count = 0;
	    for (int num : arr) {
	        sum += num;
	        count += map.getOrDefault(sum - k, 0);
	        map.put(sum, map.getOrDefault(sum, 0) + 1);
	    }
	    return count;
	}

	//PATTERN 4: IN-PLACE (1D)

	//1.Reverse array.Input:-[1,2,3,4] output:-[4,3,2,1]
	//2.Rotate left by 1. Input:-[1,2,3,4] output:-[2,3,4,1]
	void reverse(int[] arr) {
	    int l = 0, r = arr.length - 1;
	    while (l < r) {
	        int temp = arr[l];
	        arr[l++] = arr[r];
	        arr[r--] = temp;
	    }
	}

	//PATTERN 5: 2D MATRIX TRAVERSAL
	//1.Print matrix in spiral order. Input:-[[1,2,3],[4,5,6],[7,8,9]] output:- [1,2,3,6,9,8,7,4,5]
	//2.Transpose matrix Input:-[[1,2],[3,4]] output:- [[1,3],[2,4]]
	// Spiral Order Starter
	List<Integer> spiral(int[][] mat) {
	    List<Integer> res = new ArrayList<>();
	    int top = 0, bottom = mat.length - 1;
	    int left = 0, right = mat[0].length - 1;
	    while (top <= bottom && left <= right) {
	        // top row
	        for (int j = left; j <= right; j++) res.add(mat[top][j]);
	        top++;
	        // right col
	        for (int i = top; i <= bottom; i++) res.add(mat[i][right]);
	        right--;
	        // bottom row (if needed)
	        if (top <= bottom) {
	            for (int j = right; j >= left; j--) res.add(mat[bottom][j]);
	            bottom--;
	        }
	        // left col (if needed)
	        if (left <= right) {
	            for (int i = bottom; i >= top; i--) res.add(mat[i][left]);
	            left++;
	        }
	    }
	    return res;
	}

	//PATTERN 6: KADANE’S (MAX SUBARRAY)
	//1.Max subarray. Input:-sum[-2,1,-3,4,-1,2,1] output:-6
	int maxSubArray(int[] arr) {
	    int maxSoFar = arr[0], maxEndingHere = arr[0];
	    for (int i = 1; i < arr.length; i++) {
	        maxEndingHere = Math.max(arr[i], maxEndingHere + arr[i]);
	        maxSoFar = Math.max(maxSoFar, maxEndingHere);
	    }
	    return maxSoFar;
	}
	

	public static void main(String[] args) {
		

	}

}
