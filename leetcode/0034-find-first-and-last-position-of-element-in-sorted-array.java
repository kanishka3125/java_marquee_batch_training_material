// LeetCode 34 — Find First and Last Position of Element in Sorted Array | Medium
// Approach: Two binary searches for lower and upper bounds.
// Time O(log n), space O(1).
class Solution {
    public int[] searchRange(int[] nums, int target) {
        int first = bound(nums, target, false);
        if (first == nums.length || nums[first] != target) return new int[]{-1, -1};
        int afterLast = bound(nums, target, true);
        return new int[]{first, afterLast - 1};
    }

    // upper=false: first index >= target; upper=true: first index > target.
    private int bound(int[] nums, int target, boolean upper) {
        int left = 0, right = nums.length;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] > target || (!upper && nums[mid] == target)) right = mid;
            else left = mid + 1;
        }
        return left;
    }
}