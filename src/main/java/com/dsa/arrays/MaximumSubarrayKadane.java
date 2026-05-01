package com.dsa.arrays;

/**
 * Problem: Maximum Subarray
 * Pattern: Kadane's Algorithm
 *
 * Approach:
 * Keep adding elements to current sum.
 * If current sum becomes negative, reset it to 0.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */
public class MaximumSubarrayKadane {

    public int maxSubArray(int[] nums) {
        int maxSum = nums[0];
        int currentSum = 0;

        for (int num : nums) {
            currentSum += num;
            maxSum = Math.max(maxSum, currentSum);

            if (currentSum < 0) {
                currentSum = 0;
            }
        }

        return maxSum;
    }
}
