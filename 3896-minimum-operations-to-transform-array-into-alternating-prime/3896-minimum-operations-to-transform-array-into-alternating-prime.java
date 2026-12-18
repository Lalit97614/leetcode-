class Solution {
    public int findNext(boolean []isPrime ,int n,boolean find){
        int i=n;
        while(i<isPrime.length&&find!=isPrime[i]){
            i++;
        }
        return i;
    }
    public int minOperations(int[] nums) {
        int n = 200000;
      boolean []isPrime = new boolean[n]  ;
     
     isPrime[0]=true ;
     isPrime[1]=true ;
      for(int i = 2; i*i < n; i++){
        if(!isPrime[i]){
           for(int j = i*i; j < n; j += i){
            isPrime[j] = true;
           }
        }
      }
      int count =0;
      for(int i =0;i<nums.length;i++){
        if(i%2==0){
           if(!isPrime[nums[i]])  continue ;
           int c=findNext(isPrime,nums[i],false);
           count+=Math.abs(c-nums[i]);
        }
        else {
           if(isPrime[nums[i]]) continue ;
           int c=findNext(isPrime,nums[i],true);
           count+=Math.abs(c-nums[i]);
        }
      }
      return count ;
    }
}