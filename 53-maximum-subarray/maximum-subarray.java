class Solution {
    public int maxSubArray(int[] nums) {
        int maxVal=Integer.MIN_VALUE;
        int subArray=0;
        for(int i=0;i<nums.length;i++)
        {
            subArray+=nums[i];
            maxVal=Math.max(maxVal,subArray);
            if(subArray<0) subArray=0;
        }
     
    return maxVal;

    }
}