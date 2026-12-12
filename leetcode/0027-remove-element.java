// LeetCode 27 — Remove Element | Easy
// Approach: Overwrite non-matching values; time O(n), space O(1).
class Solution {
    public int removeElement(int[] nums, int val) {
        int write = 0;
        for (int x : nums) if (x != val) nums[write++] = x;
        return write;
    }
}