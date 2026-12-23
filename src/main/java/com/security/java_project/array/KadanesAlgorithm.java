package com.security.java_project.array;

import java.util.Arrays;

public class KadanesAlgorithm {
    public static int maxSubArray(int[] nums) {

        int currSum = nums[0];
        int maxSum = nums[0];

        for (int i = 1; i < nums.length; i++) {

            // Decide whether to extend the previous subarray
            // or start a new subarray
            currSum = Math.max(nums[i], currSum + nums[i]);

            // Update the maximum sum found so far
            maxSum = Math.max(currSum, maxSum);
        }

        return maxSum;
    }

    public static void main(String[] args) {

        int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

        int result = maxSubArray(nums);

        System.out.println("Input Array: " + Arrays.toString(nums));
        System.out.println("Maximum Subarray Sum: " + result);
    }
}
