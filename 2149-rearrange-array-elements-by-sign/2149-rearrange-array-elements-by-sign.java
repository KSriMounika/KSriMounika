class Solution {
    public int[] rearrangeArray(int[] nums) {

        
        ArrayList<Integer> p = new ArrayList<>();
        ArrayList<Integer> n = new ArrayList<>();
        for(int i=0; i<nums.length; i++)
        {
            if(nums[i]>0)
            {
                p.add( nums[i]);
            }
            else 
            {
                n.add(nums[i]);
            }


        }
        int k=0;
        for(int i=0; i<nums.length/2; i++)
        {
            nums[k++] = p.get(i);
            nums[k++] = n.get(i);
        }
        return nums;
    }
}