// LeetCode 26 — Remove Duplicates from Sorted Array | Easy
// Approach: Slow/fast pointers; time O(n), space O(1).
class Solution {
    public int removeDuplicates(int[] nums) {
        if (nums.length == 0) return 0;
        int write = 1;
        for (int read = 1; read < nums.length; read++) {
            if (nums[read] != nums[write - 1]) nums[write++] = nums[read];
        }
        return write;
    }
}