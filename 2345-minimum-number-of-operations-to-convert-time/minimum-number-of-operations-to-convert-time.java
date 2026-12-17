class Solution {
    public int convertTime(String current, String correct) {
        int currentHour=(current.charAt(0)-'0')*10 +(current.charAt(1) - '0');
        int currentMin=(current.charAt(3)-'0')*10+(current.charAt(4)-'0');

        int curr=currentHour*60+currentMin;

        int correctHour=(correct.charAt(0)-'0')*10 +(correct.charAt(1) - '0');
        int correctMin=(correct.charAt(3)-'0')*10+(correct.charAt(4)-'0');

        int corr=correctHour*60+correctMin;

        if(corr < curr)
        {
            corr+=1440;
        }

        int diff= corr-curr;
        System.out.println(diff);
        int count=0;
        while(diff >0)
        {
            if(diff >= 60)
            {
                count++;
                diff-=60;
            }
            else if(diff >= 15)
            {
                count++;
                diff-=15;
            }
            else if(diff>=5)
            {
                count++;
                diff-=5;
            }
            else if(diff >= 1)
            {
                count++;
                diff-=1;
            }
        }
    return count;

    }
}