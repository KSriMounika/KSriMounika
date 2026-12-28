class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {

        int c=0;
        while(x<100 ) 
        {
          
            
                if(x<70)
                {
                    if(t < fastRate) break;
                    t -= fastRate;
                }
                else
                {
                    if(t < slowRate) break;
                    t -= slowRate;
                }
                c++;
                x++;
           
        }
        return x;
        
    }
}