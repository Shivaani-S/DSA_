class Solution {
    public int convertMinutes(String s)
    {
         int min=Integer.parseInt(s.substring(0,2))*60+Integer.parseInt(s.substring(3,5));    
        return min;

    }
    public int findMinDifference(List<String> timePoints) {
        
        int[] arr=new int[timePoints.size()];
        int i=0;
         for(String s : timePoints)
         {
            arr[i++]=convertMinutes(s);
         }
         int minTime=Integer.MAX_VALUE;
         for(i=0;i<arr.length;i++)
         {
            for(int j=i+1;j<arr.length;j++)
            {
                int diff=Math.abs(arr[i]-arr[j]);
                diff=Math.min(diff ,1440 -diff);
                minTime=Math.min(minTime,diff);
            }
         }

         return minTime;
    }
}