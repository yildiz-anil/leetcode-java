package com.anil.leetcode.arrayshashing;

import java.util.HashMap;
import java.util.Map;

/**
 * 1. Two Sum — https://leetcode.com/problems/two-sum/
 *
 * <p>Pattern: Arrays &amp; Hashing
 * <p>Approach: Single pass; for each element, look up its complement (target - x)
 * in the map; if absent, store the element with its index.
 * <p>Time: O(n), Space: O(n)
 * <p>Trade-off: Sorting + two pointers gives O(n log n) time and O(1) extra space,
 * but loses the original indices (they would need to be carried separately).
 */
public class P0001TwoSum {

    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            Integer j = map.get(complement);
            if (j != null) {
                return new int[]{j, i};
            }
            map.put(nums[i], i);
        }
        throw new IllegalArgumentException("No two sum solution");
    }
}
