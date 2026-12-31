class Solution {
    public int totalFruits(int[] fruits) {
        // write your code here 
        int l=0,r=0,max=0;
        HashMap<Integer,Integer> hm=new HashMap<>();
        while(r<fruits.length)
        {
            int x=fruits[r];
            hm.put(x,hm.getOrDefault(x,0)+1);
            while(hm.size()>2)
            {
                int m=fruits[l];
                hm.put(m,hm.get(m)-1);
                if(hm.get(m)==0)
                hm.remove(m);
                l++;
            }
            max=Math.max(max,r-l+1);
            r++;
            
        }
        return max;
    }
}
