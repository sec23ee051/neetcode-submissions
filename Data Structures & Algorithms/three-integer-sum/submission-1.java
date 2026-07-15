class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
    Arrays.sort(nums);
    List<List<Integer>>sum=new ArrayList<>();
    for(int i=0;i<nums.length&&nums[i]<=0;i++){
        if(i==0||nums[i]!=nums[i-1]){
            twoSum(nums,i,sum);
        }
    }
    return sum;
    }
void twoSum(int[]nums,int i,List<List<Integer>>sum){
    int left=i+1;
    int right=nums.length-1;
    while(left<right){
        int res=nums[i]+nums[left]+nums[right];
        if(res<0){
            left++;
        }
        else if(res>0){
            right--;
        }else{
            sum.add(Arrays.asList(nums[i],nums[left++],nums[right--]));
            
            while(left<right&&nums[left]==nums[left-1]){
                ++left;
            }
        }
    }

        
}    
}
