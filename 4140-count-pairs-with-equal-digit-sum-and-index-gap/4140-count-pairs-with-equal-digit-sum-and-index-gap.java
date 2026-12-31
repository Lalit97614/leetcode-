class Solution {
    int digitSum(int n ){
        int sum =0;
        while(n>0){
            sum+=n%10;
            n/=10;
        }
        return sum;
    }
    public long countPairs(int[] nums, int d) {
        int n =nums.length;
       int []count =new int[n]; 
       for(int i=0;i<n;i++ ){
        count[i]=digitSum(nums[i]);
       }
       int left =0;
       long sum=0;
       Map<Integer,Integer> map=new HashMap<>();

       for(int i =d;i<n;i++){
        map.put(count[left],map.getOrDefault(count[left],0)+1);
        if(map.containsKey(count[i])){
          sum+=(long)map.get(count[i]);
        }
        left++;
       }
       return sum;
    }
}