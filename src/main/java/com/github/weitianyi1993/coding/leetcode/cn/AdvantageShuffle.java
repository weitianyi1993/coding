package com.github.weitianyi1993.coding.leetcode.cn;

import java.util.Arrays;

public class AdvantageShuffle {
    public int[] advantageCount(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        int n = nums1.length;
        Integer[] indices = new Integer[n];
        int[] res = new int[n];

        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }

        Arrays.sort(indices, (a, b) ->
            Integer.compare(nums2[a], nums2[b]));

        int left = 0;
        int right = n - 1;

        for (int i = 0; i < n; i++) {
            if (nums1[i] > nums2[indices[left]]) {
                res[indices[left++]] = nums1[i];
            } else {
                res[indices[right--]] = nums1[i];
            }
        }
        return res;
    }
}
