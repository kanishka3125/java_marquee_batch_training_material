// LeetCode 155 - Min Stack
// Difficulty: Medium
// Approach: Two stacks; one tracks the current minimum
// Time: O(1) for every operation; Space: O(n)

import java.util.*;

class MinStack {
    private Deque<Integer> values;
    private Deque<Integer> minimums;

    public MinStack() {
        values = new ArrayDeque<>();
        minimums = new ArrayDeque<>();
    }

    public void push(int val) {
        values.push(val);

        if (minimums.isEmpty() || val <= minimums.peek()) {
            minimums.push(val);
        }
    }

    public void pop() {
        int removed = values.pop();

        if (removed == minimums.peek()) {
            minimums.pop();
        }
    }

    public int top() {
        return values.peek();
    }

    public int getMin() {
        return minimums.peek();
    }
}
