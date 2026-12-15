package com.anil.leetcode.arrayshashing;

import java.util.HashSet;
import java.util.Set;

/**
 * 217. Contains Duplicate — https://leetcode.com/problems/contains-duplicate/
 *
 * <p>Pattern: Arrays &amp; Hashing
 * <p>Approach: Single pass; add each element to a HashSet.
 * If add() returns false, the element was already seen.
 * <p>Time: O(n), Space: O(n)
 * <p>Trade-off: Sorting first gives O(n log n) time and O(1) extra space
 * (but mutates the input). Brute force is O(n^2) time, O(1) space.
 */
public class P0217ContainsDuplicate {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>(nums.length);
        for (int num : nums) {
            if (!seen.add(num)) {
                return true;
            }
        }
        return false;
    }
}
