package com.security.java_project.array;

import java.util.ArrayList;
import java.util.List;

public class InsertInterval {
    public static int[][] insert(int[][] intervals, int[] newInterval) {

        List<int[]> result = new ArrayList<>();

        int t1 = newInterval[0];
        int t2 = newInterval[1];

        int i = 0;

        // Step 1: Add intervals before newInterval
        while (i < intervals.length && intervals[i][1] < t1) {
            result.add(intervals[i]);
            i++;
        }

        // Step 2: Merge overlapping intervals
        while (i < intervals.length && intervals[i][0] <= t2) {

            t1 = Math.min(t1, intervals[i][0]);
            t2 = Math.max(t2, intervals[i][1]);

            i++;
        }

        // Step 3: Add merged interval
        result.add(new int[]{t1, t2});

        // Step 4: Add remaining intervals
        while (i < intervals.length) {
            result.add(intervals[i]);
            i++;
        }

        return result.toArray(new int[result.size()][]);
    }

    public static void main(String[] args) {

        int[][] intervals = {
                {1, 3},
                {6, 9}
        };

        int[] newInterval = {2, 5};

        int[][] ans = insert(intervals, newInterval);

        for (int[] interval : ans) {
            System.out.println(
                    "[" + interval[0] + ", " + interval[1] + "]"
            );
        }
    }
}
