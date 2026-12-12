// LeetCode 5 — Longest Palindromic Substring | Medium
// Approach: Expand around each odd/even center; time O(n^2), space O(1).
class Solution {
    private int left, best;
    public String longestPalindrome(String s) {
        left = 0; best = 0;
        for (int i = 0; i < s.length(); i++) {
            expand(s, i, i);
            expand(s, i, i + 1);
        }
        return s.substring(left, left + best);
    }
    private void expand(String s, int l, int r) {
        while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
            l--; r++;
        }
        if (r - l - 1 > best) { left = l + 1; best = r - l - 1; }
    }
}