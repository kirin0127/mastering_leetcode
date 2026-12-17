package leetcode121_BestTimeToBuyAndSellStock;

/**
 * LeetCode 121 - Best Time to Buy and Sell Stock (Easy)
 * https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
 *
 * Given an array prices where prices[i] is the stock price on day i, pick one
 * day to buy a single share and a strictly later day to sell it so that profit
 * is maximized. Return the maximum achievable profit, or 0 if no profitable
 * transaction is possible.
 *
 * Official examples:
 * 1. prices = [7, 1, 5, 3, 6, 4] -> 5 (buy on day 2 at 1, sell on day 5 at 6).
 * 2. prices = [7, 6, 4, 3, 1]    -> 0 (no profitable transaction possible).
 *
 * Constraints:
 * - 1 <= prices.length <= 100000.
 * - 0 <= prices[i] <= 10000.
 *
 * Submit this class without its package declaration; do not submit Test.java.
 */
class Solution {
    public int maxProfit(int[] prices) {
        int min = prices[0];
        int maxProfit = 0;
        for(int i = 1; i < prices.length; i++){
            if(prices[i] < min){
                min = prices[i];
            }else{
                maxProfit = Math.max(maxProfit, prices[i] - min);
            }
        }
        return maxProfit;
    }
}
