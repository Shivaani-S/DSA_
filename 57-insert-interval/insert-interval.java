class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        ArrayList<int []> ls=new ArrayList<>();
        for(int i =0; i < intervals.length;i++)
        {
            ls.add(intervals[i]);
        }
        ls.add(newInterval);

        Collections.sort(ls , (a,b) -> Integer.compare(a[0],b[0]));
        ArrayList<int[]> ans=new ArrayList<>();
        ans.add(ls.get(0));
        for(int i=1;i<ls.size();i++)
        {
            int last[]=ans.get(ans.size()-1);
            int current[]=ls.get(i);

            if(current[0] <= last[1]) last[1] = Math.max(last[1],current[1]); 

            else ans.add(current);
        }
        return ans.toArray(new int[ans.size()][]);


         

    }
}