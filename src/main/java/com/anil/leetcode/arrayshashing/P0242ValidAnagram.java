package com.anil.leetcode.arrayshashing;

import java.util.Arrays;

/**
 * 242. Valid Anagram — https://leetcode.com/problems/valid-anagram/
 *
 * <p>Pattern: Arrays &amp; Hashing
 * <p>Approach: Count letters of both strings in two int[26] arrays
 * (index = c - 'a') and compare them.
 * <p>Time: O(n), Space: O(1) (fixed 26 slots)
 * <p>Trade-off: Sorting both strings is O(n log n) time. A HashMap
 * would support Unicode but adds overhead; int[26] only fits lowercase a-z.
 */
public class P0242ValidAnagram {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        int[] sCount = new int[26];
        int[] tCount = new int[26];
        for (int i = 0; i < s.length(); i++) {
            sCount[s.charAt(i) - 'a']++;
            tCount[t.charAt(i) - 'a']++;
        }
        return Arrays.equals(sCount, tCount);
    }
}
