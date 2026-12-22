class Solution {
    public int removeElement(int[] nums, int val) {
        int i=0,j=1,count=0,k=0;
        for(;i<nums.length;i++)
        {
            if(nums[i]==val) count++;
        }
        i=0;
        for(;j<nums.length;)
        {
            
            if(nums[i]==val && nums[i]!=nums[j])
            {
                int copy=nums[i];
                nums[i]=nums[j];
                nums[j]=copy;
                i++;
                j++;
            }
            else if (nums[i]==val && nums[i]==nums[j]) j++;
            else 
            {
                i++;
                j++;
            }
            
        }
        System.out.println(Arrays.toString(nums));
        return nums.length-count;
    }
}