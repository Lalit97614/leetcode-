class RandomizedSet {
    HashSet<Integer> set;
    Random rand= new Random();
    public RandomizedSet() {
        set = new HashSet<>();
    }
    
    public boolean insert(int val) {
        boolean flag = set.contains(val);
        set.add(val);
        return !flag;
    }
    
    public boolean remove(int val) {
       boolean flag = set.contains(val); 
       if(flag){
          set.remove(val);
       } 
       
       return flag;
    }
    
    public int getRandom() {
       int randIndex = rand.nextInt(set.size());
       int count =0;
       for(Integer t : set){
        if(count ==randIndex){
            return t;
        }
        count++;
       } 
       return -1;
    }
}

/**
 * Your RandomizedSet object will be instantiated and called as such:
 * RandomizedSet obj = new RandomizedSet();
 * boolean param_1 = obj.insert(val);
 * boolean param_2 = obj.remove(val);
 * int param_3 = obj.getRandom();
 */