class Solution {
    public int countMaxOrSubsets(int[] nums) {

        int m = nums[0];
        for(int i=1; i<nums.length; i++)
        {
            m = m | nums[i];
        }
        int c=0;
        for(int i=1; i < (1 << nums.length); i++)
        {
            int res =0;
            for(int j=0; j<nums.length; j++)
            {
                if((i & (1<<j)) != 0 )
                {
                    res = res | nums[j];
                }
            }
            if( res == m)
            {
                c++;
            }
        }
        return c;
    }
}