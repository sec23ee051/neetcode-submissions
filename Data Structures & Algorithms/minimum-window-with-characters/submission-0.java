class Solution {
    public String minWindow(String s, String t) {
     if(s.length()<t.length()||s.length()==0||t.length()==0){
        return "";
     }
     Map<Character,Integer>map=new HashMap<>();
     for (int i=0;i<t.length();i++){
          map.put(t.charAt(i),map.getOrDefault(t.charAt(i),0)+1);

    }
    int req=map.size();
    int l=0;
    int r=0;
    int create=0;
    int []ans={-1,0,0};
    Map<Character,Integer>sub=new HashMap<>();
    while(r<s.length()){
       char c=s.charAt(r);
       int count=sub.getOrDefault(c,0);
       sub.put(c,count+1);
       if(map.containsKey(c)&&sub.get(c).intValue()==map.get(c).intValue()){
        create++;
       }while(l<=r&&req==create){
        c=s.charAt(l);
          if(ans[0]==-1||ans[0]>r-l+1){
            ans[0]=r-l+1;
            ans[1]=l;
            ans[2]=r;
          }
        sub.put(c,sub.getOrDefault(c,0)-1);
         if(map.containsKey(c)&&sub.get(c).intValue()<map.get(c).intValue()){
            create--;
         }
        l++;
        }
       r++;
    }  if(ans[0]==-1){
       return "";
       }return s.substring(ans[1],ans[2]+1);
    }
}
