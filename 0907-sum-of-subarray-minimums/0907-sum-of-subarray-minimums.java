class Solution {
    public int sumSubarrayMins(int[] nums) {
        int n = nums.length;
        int []right = new int[n];
        int []left = new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<n;i++){
            while(!st.isEmpty()&&nums[st.peek()]>=nums[i]){
                st.pop();
            }
            left[i] = st.isEmpty()?-1:st.peek();

            st.push(i);
        }

        while (!st.empty()) st.pop();
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty()&&nums[st.peek()]>nums[i]){
                st.pop();
            }
            right[i] = st.isEmpty()?n:st.peek();
            st.push(i);
        }


         long sum =0;
        for(int i =0;i<n;i++){
            long c = (long)(i-left[i])*(right[i]-i);
              sum+=c*nums[i];
              sum = sum%1000000007;
        }
   return (int)sum ;
    }
}