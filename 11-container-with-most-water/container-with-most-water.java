class Solution {
    public int maxArea(int[] height) {

        if(height.length == 2)
        return 1*Math.min(height[0],height[1]);
        int i=0,j=height.length-1;
        int maxAreaa=0;
        while(i<j)
        {
            int newArea=(j-i)* Math.min(height[j],height[i]);
             maxAreaa=Math.max(maxAreaa,newArea);
            if(height[i] < height[j]) i++;
            else j--;
        }
        return maxAreaa;
    }
}