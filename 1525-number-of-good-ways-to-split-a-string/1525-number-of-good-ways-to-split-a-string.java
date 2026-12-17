class Solution {
    public int bitCount(int n ){
        int c =0;
        while(n>0){
            c+=(n&1);
            n=n>>1;
        }
        return c;
    }
    public int numSplits(String s) {
        int n = s.length();
        int left =0;
        int right =0;
        int []count = new int[26];
      for(int i=0;i<n;i++){
        int t = s.charAt(i)-'a';
        count[t]++;
        left = left|(1<<(t));
      }
       int c=0;
      for(int i=n-1;i>=0;i--){
        int t = s.charAt(i)-'a';
        count[t]--;
        right= right|(1<<(t));
        if(count[t]<=0){
            left=left&(~(1<<(t)));
        }
        if(bitCount(left)==bitCount(right)){
            c++;
        }
      }
      return c;
    }
}