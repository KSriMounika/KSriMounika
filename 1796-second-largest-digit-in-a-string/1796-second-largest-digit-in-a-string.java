class Solution {
    public int secondHighest(String s) {

        HashSet<Integer> l = new HashSet<>();
        for(int i=0; i<s.length(); i++)
        {
            char ch = s.charAt(i);
            if(Character.isDigit(ch))
            {
                l.add(Character.getNumericValue(ch));
            }
        }
        Integer[] arr = l.toArray(new Integer[0]);
        Arrays.sort(arr);
        if(arr.length > 1)
        {
            for(int i=0; i<arr.length; i++)
            {
                return arr[arr.length-2];
            }
        }
        return -1;
    }
}