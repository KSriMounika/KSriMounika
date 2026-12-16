class Solution {
    public int ds(int n)
    {
        int temp = n;
        int s = 0;
        while(temp >0)
        {
            s += temp%10;
            temp /= 10;
        }
        return s;
    }
    public long countPairs(int[] nums, int d) {

        HashMap<Integer, Integer> h = new HashMap<>();
        long c=0;
        for(int j=0; j<nums.length; j++)
        {
            int i = j-d;
            if(j-d >= 0)
            {
               int res1 = ds(nums[j-d]);
               h.put(res1, h.getOrDefault(res1, 0)+1);
            }
            int res2 = ds(nums[j]);
            c += h.getOrDefault(res2, 0);

            

        }
        return c;
    }
}