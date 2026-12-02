class Solution {
    public int maxProfit(int[] prices) {
        int m=0;
        int min=prices[0];
        for(int i=0;i<prices.length;i++){
            m=Math.max(prices[i]-min,m);
            min=Math.min(prices[i],min);
        }
        return m;
    }
}