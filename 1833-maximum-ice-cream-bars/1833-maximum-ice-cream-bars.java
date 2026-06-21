class Solution {
    public int maxIceCream(int[] costs, int coins) {
        final int MAX_COST = 100000;
        int[] freq = new int[MAX_COST + 1];
        for (int cost : costs) {
            freq[cost]++;
        }
        int ans = 0;
        for (int cost = 1; cost <= MAX_COST; cost++) {
            if (freq[cost] == 0) {
                continue;
            }
            int canBuy = Math.min(freq[cost], coins / cost);
            ans += canBuy;
            coins -= canBuy * cost;
        }
        return ans;
    }
}