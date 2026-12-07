class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {

        int m = Integer.MIN_VALUE;
        for(int i=0; i<candies.length; i++)
        {
            m = Math.max(m, candies[i]);
        }
        ArrayList<Boolean> l = new ArrayList<>();
        for(int i=0; i<candies.length; i++)
        {
            int s = extraCandies + candies[i];
            if(s>=m)
            {
                l.add(true);
            }
            else
            {
                l.add(false);
            }
        }
        return l;
        
    }
}