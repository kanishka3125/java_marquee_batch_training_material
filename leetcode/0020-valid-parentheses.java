// LeetCode 20 - Valid Parentheses
// Difficulty: Easy
// Approach: Stack; each closing bracket must match the latest opening bracket
// Time: O(n); Space: O(n)

import java.util.*;

class Solution {
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();

        for (char ch : s.toCharArray()) {
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            } else {
                if (stack.isEmpty()) {
                    return false;
                }

                char open = stack.pop();
                if ((ch == ')' && open != '(')
                        || (ch == '}' && open != '{')
                        || (ch == ']' && open != '[')) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }
}
