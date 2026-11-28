class Solution {
    public int maxProfit(int[] prices) {
        int buy = 0;
        int out = 0;

        for (int sell = 1; sell < prices.length; sell++) {
            if (prices[sell] < prices[buy]) {
                buy = sell;
            } else {
                out = Math.max(out, prices[sell] - prices[buy]);
            }
        }

        return out;
    }
}
