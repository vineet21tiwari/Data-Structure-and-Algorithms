package com.dsa.binary_search;

/**
 * Problem: Binary Search
 * Pattern: Classic Binary Search
 *
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 */
public class BinarySearchExample {

    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                return mid;
            }

            if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }
}
