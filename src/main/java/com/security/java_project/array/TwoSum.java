package com.security.java_project.array;

import java.util.Arrays;
import java.util.HashMap;

public class TwoSum {
    public static int[] twoSum(int[] nums, int target) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int[] res = new int[2];

        for (int i = 0; i < nums.length; i++) {

            int complement = target - nums[i];

            if (map.containsKey(complement)) {

                res[0] = map.get(complement);
                res[1] = i;

                return res;
            }

            map.put(nums[i], i);
        }

        return res;
    }

    public static void main(String[] args) {

        int[] nums = {2, 7, 11, 15};
        int target = 9;

        int[] result = twoSum(nums, target);

        System.out.println("Input Array: " + Arrays.toString(nums));
        System.out.println("Target: " + target);
        System.out.println("Result Indices: " + Arrays.toString(result));

        System.out.println("Numbers: " +
                nums[result[0]] + " + " + nums[result[1]]);

    }
}
