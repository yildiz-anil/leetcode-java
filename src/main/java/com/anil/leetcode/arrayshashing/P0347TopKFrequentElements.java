package com.anil.leetcode.arrayshashing;

import java.util.*;

/**
 * 347. Top K Frequent Elements — https://leetcode.com/problems/top-k-frequent-elements/
 *
 * <p>Pattern: Arrays &amp; Hashing
 * <p>Approach: Count each number with a HashMap, copy the entries into a list,
 * sort it by count in descending order and return the first k keys.
 * <p>Time: O(n log n) (sorting dominates), Space: O(n) (map and list hold up to n distinct numbers)
 * <p>Trade-off: Sorting is simple and easy to read. Bucket sort (index = count)
 * would be O(n) time, but it needs more code and an extra list of buckets.
 */
public class P0347TopKFrequentElements {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> frequentElementsMap = new HashMap<>();
        for (int num : nums) {
            if (!frequentElementsMap.containsKey(num)) {
                frequentElementsMap.put(num, 1);
            } else {
                frequentElementsMap.put(num, frequentElementsMap.get(num) + 1);
            }
        }
        List<Map.Entry<Integer, Integer>> frequentElementsList = new ArrayList<>(frequentElementsMap.entrySet());
        frequentElementsList.sort((a, b) -> Integer.compare(b.getValue(), a.getValue()));
        int[] solution = new int[k];
        for (int i=0; i<k; i++) {
            solution[i] = frequentElementsList.get(i).getKey();
        }
        return solution;
    }
}
