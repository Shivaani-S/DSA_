class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> mp=new HashMap<>();
                int i,j=0;
        for( i=0;i<nums.length;i++)
        {
            mp.put(nums[i],i);
        }
        for( i=0;i<nums.length;i++)
        {
            if(mp.containsKey(target-nums[i]))
            {j=mp.get(target-nums[i]);
            if(i!=j)
            break;}
        }

        return new int[]{i,j};
}}