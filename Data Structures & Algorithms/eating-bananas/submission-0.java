class Solution {
    public int minEatingSpeed(int[] piles, int h) {
    int l=1;
    
    
    int r=0;
    int res=r;
    for(int p:piles){
        r=Math.max(r,p);
    }while(l<=r){
        int k=(r+l)/2;
        long tot=0;
        for(int p:piles){

        
        tot+=Math.ceil((double)p/k);
        }
    if(tot<=h){
        res=k;
        r=k-1;
    } else{
        l=k+1;
    }
    }
    return res;   
    }
}
