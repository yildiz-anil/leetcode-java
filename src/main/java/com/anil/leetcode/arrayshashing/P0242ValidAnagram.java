package com.anil.leetcode.arrayshashing;

/**
 * 242. Valid Anagram — https://leetcode.com/problems/valid-anagram/
 *
 * <p>Pattern: Arrays &amp; Hashing
 * <p>Approach: One int[26] (index = c - 'a'): +1 for each char of s,
 * -1 for each char of t. All slots zero means anagram.
 * <p>Time: O(n), Space: O(1) (fixed 26 slots)
 * <p>Trade-off: Sorting both strings is O(n log n) time. A HashMap
 * would support Unicode but adds overhead; int[26] only fits lowercase a-z.
 */
public class P0242ValidAnagram {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        int[] count = new int[26];
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }
        for (int c : count) {
            if (c != 0) {
                return false;
            }
        }
        return true;
    }
}
