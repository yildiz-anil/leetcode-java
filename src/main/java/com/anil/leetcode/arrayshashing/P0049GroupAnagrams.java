package com.anil.leetcode.arrayshashing;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/**
 * 49. Group Anagrams — https://leetcode.com/problems/group-anagrams/
 *
 * <p>Pattern: Arrays &amp; Hashing
 * <p>Approach: Sort each word's letters to get a key ("eat" -> "aet").
 * Group words in a HashMap<key, List<word>>; return the map's values.
 * <p>Time: O(n * k log k), Space: O(n * k)
 * (n = number of words, k = max word length)
 * <p>Trade-off: An int[26] count key avoids sorting, giving O(n * k) time,
 * but the key is harder to build and read.
 */
public class P0049GroupAnagrams {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> values = new HashMap<>();
        for (String str : strs) {
            char[] charArray = str.toCharArray();
            Arrays.sort(charArray);
            String key = new String(charArray);
            if (!values.containsKey(key)) {
                values.put(key, new ArrayList<>());
            }
            values.get(key).add(str);
        }
        return new ArrayList<>(values.values());
    }
}
