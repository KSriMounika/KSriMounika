class Solution {
    public int firstUniqueFreq(int[] nums) {

        HashMap<Integer, Integer> m = new HashMap<>();
        for(int i=0; i<nums.length; i++)
        {
            m.put(nums[i], m.getOrDefault(nums[i], 0)+1);
        }
        HashMap<Integer, Integer> m1 = new HashMap<>();
        for(Map.Entry<Integer, Integer> entry : m.entrySet())
        {
            int res = entry.getValue();
            m1.put(res, m1.getOrDefault(res, 0)+1);
        }
        for(int i=0; i<nums.length; i++)
        {
            if(m1.get(m.get(nums[i]))==1)
            {
                return nums[i];
            }
        }
        return -1;
        
    }
}