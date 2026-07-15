class Solution {
    public int longestConsecutive(int[] nums) {
    if(nums.length==0){
        return 0;
    }
    HashSet<Integer>seq=new HashSet<>();
    for(int i=0;i<nums.length;i++){
        seq.add(nums[i]);
    }int longest=1;
     for(int n:seq){
       if(seq.contains(n-1)){
        continue;
       }
       int curr=n;
       int sub=1;
     
     while(seq.contains(curr+1)){
        curr++;
        sub++;
     } 
     longest=Math.max(longest,sub) ; 
    }
    return longest;
    }
}
