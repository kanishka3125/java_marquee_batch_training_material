// LeetCode 35 — Search Insert Position | Easy
// Approach: Lower-bound binary search; time O(log n), space O(1).
class Solution {
    public int searchInsert(int[] nums, int target) {
        int l = 0, r = nums.length;
        while (l < r) {
            int mid = l + (r - l) / 2;
            if (nums[mid] < target) l = mid + 1;
            else r = mid;
        }
        return l;
    }
}