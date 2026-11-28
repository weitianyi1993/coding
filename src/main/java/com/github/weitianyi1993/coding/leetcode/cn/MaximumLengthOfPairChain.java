package com.github.weitianyi1993.coding.leetcode.cn;

import java.util.Arrays;

public class MaximumLengthOfPairChain {
    public int findLongestChain(int[][] pairs) {
        Arrays.sort(pairs, (a, b) -> (a[0] == b[0] ? a[1] - b[1] : a[0] - b[0]));
        int[] curr = pairs[0];
        int count = 1;
        for (int i = 1; i < pairs.length; i++) {
            if (pairs[i][0] <= curr[1]) {
                if (pairs[i][1] < curr[1]) {
                    curr = pairs[i];
                }
            }
            else {
                count++;
                curr = pairs[i];
            }
        }
        return count;
    }
}
