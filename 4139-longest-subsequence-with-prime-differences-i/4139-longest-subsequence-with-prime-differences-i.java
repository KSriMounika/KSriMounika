class Solution {
    public int longestGoodSubsequence(int[] nums) {

        // int len = Integer.MIN_VALUE;
        // for(int i=0; i<nums.length; i++)
        // {
           
        //     for(int j = i+1; j<nums.length; j++)
        //     {
        //         int d = j-i;
        //         if(d % 2 == 0)
        //         {
                  
        //             len = Math.max(len, j-i+1);
        //         }
        //     }
        // }
        return (nums.length+1)/2;
        
    }
}