class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit=0;
        int purchase=prices[0];

        for(int i=0;i<prices.length;i++)
        {
            if(prices[i] < purchase) purchase = prices[i];
            else maxProfit = Math.max(maxProfit , prices[i]-purchase);
        }


        return maxProfit;
    }
}