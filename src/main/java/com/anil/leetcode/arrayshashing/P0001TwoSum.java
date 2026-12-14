package com.anil.leetcode.arrayshashing;

import java.util.HashMap;
import java.util.Map;

/**
 * 1. Two Sum — https://leetcode.com/problems/two-sum/
 *
 * <p>Pattern: Arrays &amp; Hashing
 * <p>Yaklaşım: Tek geçişte her eleman için complement'i (target - x) map'te ara;
 * yoksa elemanı index'iyle map'e koy.
 * <p>Time: O(n), Space: O(n)
 * <p>Trade-off: Sıralayıp two pointers O(n log n) time, O(1) ekstra space verir
 * ama orijinal index'leri kaybettirir (index'leri ayrıca taşımak gerekir).
 */
public class P0001TwoSum {

    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            Integer j = seen.get(target - nums[i]);
            if (j != null) {
                return new int[] {j, i};
            }
            seen.put(nums[i], i);
        }
        throw new IllegalArgumentException("No two sum solution");
    }
}
