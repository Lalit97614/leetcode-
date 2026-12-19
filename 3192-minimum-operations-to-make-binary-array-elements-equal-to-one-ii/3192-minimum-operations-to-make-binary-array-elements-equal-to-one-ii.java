class Solution {
    public int minOperations(int[] nums) {
      int ans =0;
      int t=nums[0];
      for(int i=1;i<nums.length;i++){
         if(t==nums[i]){
            continue;
         }
         else{
            ans++;
            t=nums[i];
         }
      }  
      if(nums[0]==0){
        ans++;
      }
      return ans;
    }
}