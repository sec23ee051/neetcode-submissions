class Solution {
    public int[] topKFrequent(int[] nums, int k) {
    if(k==nums.length){
        return nums;
    }
    Map<Integer,Integer>top=new HashMap<>();
    for(int n:nums){
        top.put(n,top.getOrDefault(n,0)+1);
    }
    Queue<Integer>cnt=new PriorityQueue<>
    ((a,b)->top.get(a)-top.get(b));
    for(int n:top.keySet()){
    cnt.add(n);
    if(cnt.size()>k){
        cnt.poll();
    }
    }
    int[]ans=new int[k];
    for(int i=0;i<k;i++){
       ans[i]=cnt.poll();
    }
        return ans;
    



    }
}
