class Solution {
    public String kthDistinct(String[] arr, int k) {

        HashMap<String, Integer> freq = new HashMap<>();
        for(int i=0; i<arr.length; i++)
        {
            freq.put(arr[i], freq.getOrDefault(arr[i], 0)+1);
        }
        ArrayList<String> l = new ArrayList<>();
        for(int i=0; i<arr.length; i++)
        {
            if(freq.get(arr[i]) == 1)
            {
                l.add(arr[i]);
            }
        }
        for(int i=0; i<l.size(); i++)
        {
            if(i == k-1)
            {
                return l.get(i);
            }
                
            
        }
        return "";
        
    }
}