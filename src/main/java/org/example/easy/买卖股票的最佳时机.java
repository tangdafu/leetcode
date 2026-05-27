package org.example.easy;

public class 买卖股票的最佳时机 {
    public int maxProfit(int[] prices) {
        int minValue = prices[0];
        int maxP = 0;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] - minValue > maxP) {
                maxP = prices[i] - minValue;
            }
            if (prices[i] < minValue) minValue = prices[i];
        }
        return maxP;
    }
}
