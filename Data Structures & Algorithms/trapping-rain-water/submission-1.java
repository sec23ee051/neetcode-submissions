class Solution {
    public int trap(int[] height) {
      int left=0;
      int right=height.length-1;
      int ans=0;
      int heigh=0;
      while(left<right){
      if(heigh-height[left]>0){
        ans+=heigh-height[left];
      }if(heigh-height[right]>0){
        ans+=heigh-height[right];
      }if(height[left]<height[right]){
        heigh=Math.max(heigh,height[left]);
        left++;
      }
      else{
        heigh=Math.max(heigh,height[right]);
        right--;
      }
      }  
       return ans; 
    }
}
