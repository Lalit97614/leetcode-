class Solution {
    public long minOperationsToMakeMedianK(int[] nums, int k) {
    //   PriorityQueue<Integer> maxHeap=new PriorityQueue<>(Collections.reverseOrder());  
    //   PriorityQueue<Integer> minHeap=new PriorityQueue<>();  
    //   for(int i=0;i<nums.length;i++){
    //     if(nums[i]<=k){
    //         maxHeap.add(nums[i]);
    //     }
    //     else if(nums[i]>k){
    //         minHeap.add(nums[i]);
    //     }
    //   }
    //   int count =0;
    //   while(Math.abs(minHeap.size()-maxHeap.size())>1){
    //       if(maxHeap.size()>=minHeap.size()){
    //         int temp=maxHeap.remove();
    //         count+=Math.abs(temp-k);
    //         minHeap.add(temp);
    //       }
    //       else if(maxHeap.size()<minHeap.size()){
    //         int temp=minHeap.remove();
    //         count+=Math.abs(temp-k);
    //         maxHeap.add(temp);
    //       }
    //   }
    //   if(maxHeap.size()>minHeap.size()){
    //         int temp=maxHeap.peek();
    //         count+=Math.abs(temp-k);
    //       }
    //       else if(maxHeap.size()<minHeap.size()){
    //         int temp=minHeap.peek();
    //         count+=Math.abs(temp-k);
    //       }


        Arrays.sort(nums);
        int mid = nums.length/2;
        long count =0;
        if(nums[mid]>k){
            int j = mid ;
           while(j>=0&&nums[j]>k){
            count+=nums[j--]-k;
           }
        }
        else if(nums[mid]<k){
            int j = mid ;
           while(j<nums.length&&nums[j]<k){
            count+=k-nums[j++];
           }  
        }
      return count;
    }
}