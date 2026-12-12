// LeetCode 2089 — Find Target Indices After Sorting Array | Easy
// Approach: Count values smaller than target and occurrences of target.
// The target's sorted indices are [smaller, smaller + count - 1].
// Time O(n), space O(1) auxiliary (excluding output).
import java.util.*;

class Solution {
    public List<Integer> targetIndices(int[] nums, int target) {
        int smaller = 0, equal = 0;
        for (int x : nums) {
            if (x < target) smaller++;
            else if (x == target) equal++;
        }

        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < equal; i++) result.add(smaller + i);
        return result;
    }
}