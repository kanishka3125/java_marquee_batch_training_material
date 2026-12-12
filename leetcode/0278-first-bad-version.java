// LeetCode 278 — First Bad Version | Easy
// Binary search lower bound. Time O(log n), space O(1).
// VersionControl and isBadVersion are supplied by LeetCode.
public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int l = 1, r = n;
        while (l < r) {
            int mid = l + (r - l) / 2;
            if (isBadVersion(mid)) r = mid;
            else l = mid + 1;
        }
        return l;
    }
}