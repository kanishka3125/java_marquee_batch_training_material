// LeetCode 121 — Best Time to Buy and Sell Stock | Easy
// Approach: Track minimum price and best profit; time O(n), space O(1).
class Solution {
    public int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE, best = 0;
        for (int price : prices) {
            minPrice = Math.min(minPrice, price);
            best = Math.max(best, price - minPrice);
        }
        return best;
    }
}