class Solution {
    public int countHomogenous(String s) {
        char ch = s.charAt(0);
        long count =0;
        long t =1;
        int mod=1000000007;
       for(int i=1;i<s.length();i++){
          
         if(ch==s.charAt(i)){
            t++;
         }
         else {
            
            ch = s.charAt(i);
            count+=((long)t*(t+1))/2;
            count =count%mod;
            t=1;
         }
       } 
       count+=((long)t*(t+1))/2;
       count %= mod;
       return (int)count;
    }
}