class Solution {

    public int longestGoodSubsequence(int[] nums) {
       int n =nums.length;
       int max =0;
       for(int i =0;i<n;i++){
        max =Math.max(max,nums[i]);
       }
       boolean isPrime[]=new boolean[max+1];
       isPrime[0]=true;
       isPrime[1]=true;
       for(int i =2;i*i<max+1;i++){
        if(!isPrime[i]){
            for(int j=i*i;j<max+1;j+=i){
                isPrime[j]=true ;
            }
        }
       }
       int dp[]=new int[n];
       Arrays.fill(dp,1);
       int ans=1;
       for(int i =0;i<n;i++){
        for(int j=i+1;j<n;j++){
            int diff=Math.abs(nums[i]-nums[j]);
            if(!isPrime[diff]){
               dp[j] = Math.max(dp[j], dp[i] + 1);
                ans = Math.max(ans, dp[j]);
            }
        }
       }
       return ans;
    }
}