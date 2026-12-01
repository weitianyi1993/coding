package com.github.weitianyi1993.coding.leetcode.cn;

import java.util.HashMap;
import java.util.Map;

public class MaximizeGreatnessOfAnArray {
    public int maximizeGreatness(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        int maxFreq = 0;

        for (int num : nums) {
            int freq = map.getOrDefault(num, 0) + 1;
            map.put(num, freq);
            maxFreq = Math.max(maxFreq, freq);
        }

        return nums.length - maxFreq;
    }
}
