class Solution {
    public int findMin(int[] nums) {
        int res=nums[0];
        for(int n:nums){
            res=Math.min(res,n);
            
        }
        return res;
    }
}
