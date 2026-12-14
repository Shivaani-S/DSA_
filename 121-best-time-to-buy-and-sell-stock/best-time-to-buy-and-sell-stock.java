class Solution {
    public int maxProfit(int[] prices) {
        int maxprofit=0;
        int buy=0;

        for(int i=1;i<prices.length;i++)
        {
            if(prices[i]<prices[buy]) buy=i;
            else if(maxprofit < prices[i]-prices[buy]) maxprofit=prices[i]-prices[buy];
        }
        return maxprofit;
    }
}