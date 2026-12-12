// LeetCode 136 — Single Number | Easy
// XOR cancels equal pairs. Time O(n), space O(1).
class Solution {
    public int singleNumber(int[] nums) {
        int result = 0;
        for (int x : nums) result ^= x;
        return result;
    }
}