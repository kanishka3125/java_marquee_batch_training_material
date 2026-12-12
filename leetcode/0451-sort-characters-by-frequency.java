// LeetCode 451 — Sort Characters By Frequency | Medium
// Approach: Frequency map + max heap.
// Time O(n log k), space O(n), where k is the number of distinct characters.
import java.util.*;

class Solution {
    public String frequencySort(String s) {
        Map<Character, Integer> frequency = new HashMap<>();
        for (char c : s.toCharArray()) frequency.put(c, frequency.getOrDefault(c, 0) + 1);

        PriorityQueue<Character> maxHeap = new PriorityQueue<>(
            (a, b) -> Integer.compare(frequency.get(b), frequency.get(a))
        );
        maxHeap.addAll(frequency.keySet());

        StringBuilder result = new StringBuilder();
        while (!maxHeap.isEmpty()) {
            char c = maxHeap.poll();
            for (int i = 0; i < frequency.get(c); i++) result.append(c);
        }
        return result.toString();
    }
}