// LeetCode 901 - Online Stock Span
// Difficulty: Medium
// Approach: Monotonic decreasing stack of {price, span}
// Time: O(1) amortized per next call; Space: O(n)

import java.util.*;

class StockSpanner {
    private Deque<int[]> stack;

    public StockSpanner() {
        stack = new ArrayDeque<>();
    }

    public int next(int price) {
        int span = 1;

        while (!stack.isEmpty() && stack.peek()[0] <= price) {
            span += stack.pop()[1];
        }

        stack.push(new int[]{price, span});
        return span;
    }
}
