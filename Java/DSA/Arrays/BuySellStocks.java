package DSA.Arrays;

/*
Problem: LC 121 - Best Time to Buy and Sell Stock

Question: You are given an array prices where prices[i] is the price of a given stock on the ith day. You want to maximize your profit by choosing a single day to buy one stock and choosing a different day in the future to sell that stock. Return the maximum profit you can achieve from this transaction. If you cannot achieve any profit, return 0.

Problem Link: https://leetcode.com/problems/best-time-to-buy-and-sell-stock/description/

Pattern / Tag: Greedy - Arrays (Running Minimum / Single-Pass Tracking)

Solving Logic:
- Core idea: To sell on day i for the most profit, you want the lowest price from any earlier day. Keep buyPrice as the cheapest price seen so far; if today's price is higher, check the profit (arr[i] - buyPrice) and update maxProfit, otherwise make today the new cheaper buyPrice.
- Edge cases: null, empty, or single-day arrays return 0; strictly decreasing prices (e.g., {7, 6, 4, 3, 1}) never generate positive profit and return 0; if price constraints are very large, keep profit differences within int range.
- Time Complexity: O(n)
- Space Complexity: O(1)
*/

public class BuySellStocks {
    public static void main(String[] args) {
        int prices[] = { 7, 1, 5, 3, 6, 4 };
        System.out.println("Max Profit = " + maxProfit(prices));
    }

    private static int maxProfit(int[] arr) {
        if (arr == null || arr.length < 1) {
            return 0;
        }

        int buyPrice = arr[0];
        int maxProfit = 0;

        for (int i = 1; i < arr.length; i++) {
            if (buyPrice < arr[i]) {
                maxProfit = Math.max(maxProfit, arr[i] - buyPrice);
            } else {
                buyPrice = arr[i];
            }
        }

        return maxProfit;
    }
}
