class Solution {
HashMap<Integer,HashSet<Integer>> map;
Random rand= new Random();
    public Solution(int[] nums) {
        map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.putIfAbsent(nums[i],new HashSet<>());
            map.get(nums[i]).add(i);
        }
    }
    
    public int pick(int target) {
        HashSet<Integer> set = map.get(target);
        int randomIndex = rand.nextInt(set.size());
    int count =0;
        for(Integer t : set){
            if(count==randomIndex ){
                return t;
            }
            count++;
        }
        return -1;
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(nums);
 * int param_1 = obj.pick(target);
 */