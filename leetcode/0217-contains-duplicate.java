// LeetCode 217 — Contains Duplicate | Easy
// HashSet lookup. Time O(n), space O(n).
import java.util.*;
class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int x : nums) if (!seen.add(x)) return true;
        return false;
    }
}