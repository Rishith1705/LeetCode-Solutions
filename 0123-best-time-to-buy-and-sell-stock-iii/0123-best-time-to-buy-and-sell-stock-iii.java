class Solution {
    public int maxProfit(int[] prices) {
        int buy1= -prices[0];
        int buy2= -prices[0];
        int profit1=0;
        int profit2=0;
        for (int p:prices) {
            buy1=Math.max(buy1, -p);
            profit1=Math.max(profit1,buy1 + p);
            buy2=Math.max(buy2,profit1 - p);
            profit2=Math.max(profit2,buy2 + p);
        }
        return profit2;
    }
}