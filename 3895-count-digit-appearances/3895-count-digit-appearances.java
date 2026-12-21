class Solution {
    public int countDigitOccurrences(int[] nums, int digit) {

        int c=0;
        for(int i=0; i<nums.length; i++)
        {
            int temp = nums[i];
            while(temp > 0)
            {
                int res = temp%10;
                if(res == digit)
                {
                    c++;
                }
                temp = temp/10;
            }
        }
        return c;
        
    }
}