class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double maxAvg=0;
        int i;
        int avg=0;
        for( i=0;i<k;i++)
        {
            avg+=nums[i];
        }
        maxAvg=(double)avg/k;
        for(int j=0;j<nums.length-k;j++)
        {
             avg=avg+nums[i]-nums[j];
            maxAvg=Math.max(maxAvg,(double)avg/k);
            i++;
        }
        return maxAvg;
    }
}