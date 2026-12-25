class Solution {
    public int calculateScore(String word, String chars, int[] limits) {

        int s=0;
        int[] count = new int[chars.length()];
        for(int i=0; i<word.length(); i++)
        {
            for(int j=0; j<chars.length(); j++)
            {
                if(word.charAt(i) == chars.charAt(j))
                {
                    if(count[j] < limits[j])
                    {
                       s += 1;
                        count[j]++;
                    }
                    break;
                }
            }
        }
        return s;
    }
}