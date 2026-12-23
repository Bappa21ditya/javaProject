package com.security.java_project.array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeInterval {
    public static int[][] merge(int[][] intervals) {

        // Step 1: Sort intervals based on starting point
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> result = new ArrayList<>();

        // Step 2: Take the first interval
        int t1 = intervals[0][0];
        int t2 = intervals[0][1];

        // Step 3: Traverse remaining intervals
        for (int i = 1; i < intervals.length; i++) {

            int x = intervals[i][0];
            int y = intervals[i][1];

            // Overlapping intervals
            if (t2 >= x) {
                t2 = Math.max(t2, y);
            }

            // Non-overlapping intervals
            else {
                result.add(new int[]{t1, t2});

                t1 = x;
                t2 = y;
            }
        }

        // Step 4: Add the remaining interval
        result.add(new int[]{t1, t2});

        // Step 5: Convert List to 2D array
        return result.toArray(new int[result.size()][]);
    }

    public static void main(String[] args) {

        int[][] intervals = {
                {1, 3},
                {2, 6},
                {8, 10},
                {15, 18}
        };

        int[][] ans = merge(intervals);

        for (int[] interval : ans) {
            System.out.println(
                    "[" + interval[0] + ", " + interval[1] + "]"
            );
        }
    }
}




