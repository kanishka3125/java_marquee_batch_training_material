// LeetCode 344 — Reverse String | Easy
// Two-pointer swaps. Time O(n), space O(1).
class Solution {
    public void reverseString(char[] s) {
        int l = 0, r = s.length - 1;
        while (l < r) {
            char t = s[l]; s[l++] = s[r]; s[r--] = t;
        }
    }
}