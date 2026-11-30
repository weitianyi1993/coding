package com.github.weitianyi1993.coding.leetcode.cn;

import java.util.Arrays;

public class BoatsToSavePeople {
    public int numRescueBoats(int[] people, int limit) {
        int n = people.length;
        int l = 0;
        int r = n - 1;
        int ans = 0;
        Arrays.sort(people);
        while (l < r) {
            if (people[l] + people[r] > limit) {
                r--;
                ans++;
            } else {
                r--;
                l++;
                ans++;
            }
        }
        return l == r ? ans + 1 : ans;
    }

}
