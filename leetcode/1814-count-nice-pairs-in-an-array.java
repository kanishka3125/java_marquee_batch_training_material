// LeetCode 1814 — Count Nice Pairs in an Array | Medium
// Approach: Group equal (num - reverse(num)) values with a frequency map.
// For each value, add the number of previous matching values.
// Time O(n * d), space O(n), where d is the number of digits.
import java.util.*;

class Solution {
    private static final int MOD = 1_000_000_007;

    public int countNicePairs(int[] nums) {
        Map<Integer, Integer> frequency = new HashMap<>();
        long answer = 0;

        for (int num : nums) {
            int key = num - reverse(num);
            int seen = frequency.getOrDefault(key, 0);
            answer = (answer + seen) % MOD;
            frequency.put(key, seen + 1);
        }
        return (int) answer;
    }

    private int reverse(int num) {
        int result = 0;
        while (num > 0) {
            result = result * 10 + num % 10;
            num /= 10;
        }
        return result;
    }
}