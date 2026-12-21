class Solution {
    public long forSmaller(int []arr){
        int n =arr.length;
        int []left = new int[n];
        int []right= new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<n;i++){
           while(!st.isEmpty()&&arr[st.peek()]>=arr[i]){
            st.pop();
           }
          left[i]=st.isEmpty()?-1:st.peek();
           st.push(i); 
        }
        while(!st.isEmpty()){
            st.pop();
        }
        for(int i=n-1;i>=0;i--){
           while(!st.isEmpty()&&arr[st.peek()]>arr[i]){
            st.pop();
           }
          right[i]=st.isEmpty()?n:st.peek();
           st.push(i); 
        }
        long sum =0;
        for(int i=0;i<n;i++){
            long diff=(long)(i-left[i])*(right[i]-i);
            sum+=diff*arr[i];
        }
        return sum;
    }
    public long forLarger(int []arr){
        int n =arr.length;
        int []left = new int[n];
        int []right= new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<n;i++){
           while(!st.isEmpty()&&arr[st.peek()]<=arr[i]){
            st.pop();
           }
          left[i]=st.isEmpty()?-1:st.peek();
           st.push(i); 
        }
        while(!st.isEmpty()){
            st.pop();
        }
        for(int i=n-1;i>=0;i--){
           while(!st.isEmpty()&&arr[st.peek()]<arr[i]){
            st.pop();
           }
          right[i]=st.isEmpty()?n:st.peek();
           st.push(i); 
        }
        long sum =0;
        for(int i=0;i<n;i++){
            long diff=(long)(i-left[i])*(right[i]-i);
            sum+=diff*arr[i];
        }
        return sum;
    }
   public long subArrayRanges(int[] nums) {
    return forLarger(nums) - forSmaller(nums);
}
}